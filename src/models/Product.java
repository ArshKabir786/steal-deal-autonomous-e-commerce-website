package models;

public class Product {
    private int id;
    private String name;
    private String description;
    private double price;
    private double originalPrice;
    private String imageUrl;
    private String category;
    private double rating;
    private int reviewCount;
    private boolean inStock;
    private String brand;
    private String warranty;
    private String highlights;
    private boolean isNew;
    private long saleEndTime; // epoch millis for sale countdown (0 = no sale timer)

    public Product(int id, String name, String description, double price, double originalPrice,
                   String imageUrl, String category, double rating, int reviewCount, boolean inStock,
                   String brand, String warranty, String highlights, boolean isNew, long saleEndTime) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.originalPrice = originalPrice;
        this.imageUrl = imageUrl;
        this.category = category;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.inStock = inStock;
        this.brand = brand;
        this.warranty = warranty;
        this.highlights = highlights;
        this.isNew = isNew;
        this.saleEndTime = saleEndTime;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public double getOriginalPrice() { return originalPrice; }
    public String getImageUrl() { return imageUrl; }
    public String getCategory() { return category; }
    public double getRating() { return rating; }
    public int getReviewCount() { return reviewCount; }
    public boolean isInStock() { return inStock; }
    public String getBrand() { return brand; }
    public String getWarranty() { return warranty; }
    public String getHighlights() { return highlights; }
    public boolean isNew() { return isNew; }
    public long getSaleEndTime() { return saleEndTime; }

    public int getDiscountPercent() {
        if (originalPrice > price && originalPrice > 0) {
            return (int) Math.round((1 - price / originalPrice) * 100);
        }
        return 0;
    }

    public String toJson() {
        return String.format(
            "{\"id\":%d,\"name\":\"%s\",\"description\":\"%s\",\"price\":%.2f,\"originalPrice\":%.2f," +
            "\"imageUrl\":\"%s\",\"category\":\"%s\",\"rating\":%.1f,\"reviewCount\":%d,\"inStock\":%b," +
            "\"discountPercent\":%d,\"brand\":\"%s\",\"warranty\":\"%s\",\"highlights\":\"%s\",\"isNew\":%b,\"saleEndTime\":%d}",
            id, escapeJson(name), escapeJson(description), price, originalPrice,
            escapeJson(imageUrl), escapeJson(category), rating, reviewCount, inStock, getDiscountPercent(),
            escapeJson(brand), escapeJson(warranty), escapeJson(highlights), isNew, saleEndTime
        );
    }

    private String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r");
    }
}
