import os, re, requests

os.makedirs('src/img', exist_ok=True)
with open('src/data/ProductRepository.java', 'r', encoding='utf-8') as f:
    content = f.read()

urls = list(set(re.findall(r'"(https?://[^"]+)"', content)))
headers = {'User-Agent': 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/115.0.0.0 Safari/537.36'}

url_map = {}
for i, url in enumerate(urls):
    ext = 'jpg'
    base = url.split('?')[0]
    if '.' in base.split('/')[-1]:
        ext = base.split('.')[-1][:4] 
        if not ext.isalnum(): ext = 'jpg'
        
    filename = f'prod_{i+1}.{ext}'
    filepath = f'src/img/{filename}'
    
    if not os.path.exists(filepath):
        try:
            r = requests.get(url, headers=headers, timeout=5)
            if r.status_code == 200:
                with open(filepath, 'wb') as f:
                    f.write(r.content)
            else:
                with open(filepath, 'wb') as f:
                    f.write(requests.get('https://placehold.co/400x400/131b2e/00b4d8.png?text=Product', headers=headers).content)
        except Exception as e:
            try:
                with open(filepath, 'wb') as f:
                    f.write(requests.get('https://placehold.co/400x400/131b2e/00b4d8.png?text=Product', headers=headers).content)
            except:
                pass
    
    url_map[url] = f'/img/{filename}'

for url, local_path in url_map.items():
    content = content.replace('"' + url + '"', '"' + local_path + '"')

with open('src/data/ProductRepository.java', 'w', encoding='utf-8') as f:
    f.write(content)

print(f'Downloaded and mapped {len(url_map)} images.')
