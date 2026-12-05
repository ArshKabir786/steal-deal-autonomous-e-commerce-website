import os, re, requests, urllib.parse

with open('src/data/ProductRepository.java', 'r', encoding='utf-8') as f:
    text = f.read()

products = []
lines = text.split('\n')
for i in range(len(lines)):
    line = lines[i]
    if 'products.add(new Product(' in line:
        m_id = re.search(r'Product\((\d+),\s*"([^"]+)"', line)
        if m_id:
            pid = m_id.group(1)
            name = m_id.group(2)
            img = None
            cat = None
            for j in range(1, 6):
                if i+j < len(lines):
                    l2 = lines[i+j]
                    if '/img/prod_' in l2:
                        img_m = re.search(r'"(/img/[^"]+)"', l2)
                        if img_m: img = img_m.group(1)
                    if '"Mobiles"' in l2 or '"Electronics"' in l2 or '"Laptops"' in l2 or '"Fashion"' in l2 or '"Home & Kitchen"' in l2 or '"Books"' in l2 or '"Sports & Fitness"' in l2 or '"Appliances"' in l2 or '"Beauty & Grooming"' in l2 or '"Toys & Games"' in l2 or '"Grocery"' in l2 or '"Furniture"' in l2 or '"Automotive"' in l2:
                        cat_m = re.search(r'"([^"]+)"', l2.strip().split(',')[0])
                        if cat_m: cat = cat_m.group(1)
            if img:
                products.append({'id': pid, 'name': name, 'img': img, 'cat': cat or 'product'})

print(f'Found {len(products)} products')

headers = {'User-Agent': 'Mozilla/5.0'}
for p in products:
    filepath = 'src' + p['img']
    if not os.path.exists(filepath):
        kw1 = p['cat'].replace(' & ', ',').replace(' ', ',')
        kw2 = p['name'].split()[0]
        kw2 = re.sub(r'[^a-zA-Z0-9]', '', kw2)
        url = f'https://loremflickr.com/400/400/{kw1},{kw2},product/all'
        try:
            r = requests.get(url, headers=headers, timeout=5)
            if r.status_code == 200:
                with open(filepath, 'wb') as f:
                    f.write(r.content)
                print(f'Downloaded {filepath} for {p["name"]}')
            else:
                print(f'Failed {filepath} ({r.status_code})')
        except Exception as e:
            print(f'Error {filepath}: {e}')
print("Done fixing images.")
