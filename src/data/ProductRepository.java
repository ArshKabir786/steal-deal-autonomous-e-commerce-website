package data;

import models.Product;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ProductRepository {
    private static ProductRepository instance;
    private final List<Product> products;

    private ProductRepository() {
        products = new ArrayList<>();
        loadProducts();
    }

    public static synchronized ProductRepository getInstance() {
        if (instance == null) {
            instance = new ProductRepository();
        }
        return instance;
    }

    private long hoursFromNow(int hours) {
        return System.currentTimeMillis() + (long) hours * 3600 * 1000;
    }

    private void loadProducts() {
        // ============= MOBILES =============
        products.add(new Product(1, "iPhone 15 Pro Max 256GB",
            "A17 Pro chip, 48MP camera system with 5x optical zoom, titanium design, USB-C, Action button. Super Retina XDR 6.7-inch display with ProMotion 120Hz.",
            1199.99, 1499.99,
            "/img/prod_8.jpg",
            "Mobiles", 4.8, 15842, true,
            "Apple", "1 Year Apple Warranty", "A17 Pro Chip | 48MP Camera | Titanium Build | USB-C | 5x Zoom | ProMotion Display", true, hoursFromNow(6)));

        products.add(new Product(2, "Samsung Galaxy S24 Ultra 512GB",
            "Snapdragon 8 Gen 3 for Galaxy, 200MP camera, built-in S Pen, 6.8-inch QHD+ Dynamic AMOLED 2X, 5000mAh, AI features, titanium frame.",
            1099.99, 1419.99,
            "/img/prod_36.png",
            "Mobiles", 4.7, 12300, true,
            "Samsung", "1 Year Samsung Warranty", "200MP Camera | S Pen Built-in | Snapdragon 8 Gen 3 | AI Features | Titanium Frame", true, hoursFromNow(4)));

        products.add(new Product(3, "OnePlus 12 16GB RAM 256GB",
            "Snapdragon 8 Gen 3, Hasselblad camera system 50MP, 100W SUPERVOOC charging, 5400mAh battery, 2K 120Hz ProXDR LTPO display.",
            799.99, 999.99,
            "/img/prod_37.png",
            "Mobiles", 4.6, 8754, true,
            "OnePlus", "1 Year Manufacturer Warranty", "Hasselblad Camera | 100W SUPERVOOC | 2K Display | 16GB RAM | OxygenOS 14", false, hoursFromNow(12)));

        products.add(new Product(4, "Google Pixel 8 Pro 256GB",
            "Google Tensor G3 chip, 50MP main camera with 48MP ultrawide, 7 years of OS updates, AI-powered photo editing, 6.7-inch Super Actua display.",
            899.99, 1099.99,
            "/img/prod_21.png",
            "Mobiles", 4.5, 6200, true,
            "Google", "2 Year Google Warranty", "Tensor G3 | 50MP Camera | Magic Eraser | 7 Year Updates | Night Sight", false, 0));

        products.add(new Product(5, "Xiaomi 14 Ultra 512GB",
            "Snapdragon 8 Gen 3, Leica Summilux optics, 50MP quad camera, 90W HyperCharge, 5000mAh battery, 2K LTPO AMOLED display.",
            999.99, 1199.99,
            "/img/prod_42.png",
            "Mobiles", 4.6, 4500, true,
            "Xiaomi", "1 Year Xiaomi Warranty", "Leica Summilux Optics | 50MP Quad Camera | 90W Fast Charge | 2K Display | Snapdragon 8 Gen 3", true, hoursFromNow(8)));

        // ============= ELECTRONICS =============
        products.add(new Product(6, "Sony WH-1000XM5 Headphones",
            "Industry-leading noise cancellation with Auto NC Optimizer, 30-hour battery, crystal clear hands-free calling, multipoint connection, ultra-comfortable lightweight design.",
            299.99, 399.99,
            "/img/prod_22.jpg",
            "Electronics", 4.7, 23400, true,
            "Sony", "1 Year Sony Warranty", "Best-in-class ANC | 30hr Battery | Multipoint | Hi-Res Audio | Speak-to-Chat", false, hoursFromNow(10)));

        products.add(new Product(7, "Apple AirPods Pro 2nd Gen",
            "Active Noise Cancellation, Adaptive Transparency, Personalized Spatial Audio with dynamic head tracking, MagSafe charging case, USB-C, IP54 dust and water resistant.",
            199.99, 249.99,
            "/img/prod_61.jpg",
            "Electronics", 4.8, 34500, true,
            "Apple", "1 Year Apple Warranty", "Active Noise Cancellation | Adaptive Transparency | Spatial Audio | USB-C | IP54", true, hoursFromNow(5)));

        products.add(new Product(8, "Samsung 65-inch 4K QLED TV",
            "Quantum Processor 4K, 100% Color Volume with Quantum Dot, Object Tracking Sound, Smart TV with Tizen OS, Gaming Hub, 120Hz refresh rate.",
            899.99, 1299.99,
            "/img/prod_35.png",
            "Electronics", 4.6, 8900, true,
            "Samsung", "2 Year Samsung Warranty", "QLED 4K | 120Hz | Quantum Processor | Object Tracking Sound | Gaming Hub", false, hoursFromNow(18)));

        products.add(new Product(9, "JBL Charge 5 Bluetooth Speaker",
            "Powerful JBL Original Pro Sound, IP67 waterproof and dustproof, 20 hours of playtime, built-in powerbank, PartyBoost for pairing multiple speakers.",
            149.99, 179.99,
            "/img/prod_16.png",
            "Electronics", 4.7, 18700, true,
            "JBL", "1 Year JBL Warranty", "IP67 Waterproof | 20hr Battery | PartyBoost | Powerbank | JBL Pro Sound", false, 0));

        products.add(new Product(10, "Sony PlayStation 5 Slim",
            "Custom AMD Zen 2 CPU, 10.28 TFLOPS GPU, 825GB SSD, 4K gaming at 120fps, DualSense wireless controller, backward compatible with PS4 games.",
            449.99, 499.99,
            "/img/prod_45.png",
            "Electronics", 4.9, 45600, true,
            "Sony", "1 Year Sony Warranty", "4K@120fps | 825GB SSD | DualSense | Ray Tracing | PS4 Compatible | Tempest 3D Audio", true, hoursFromNow(3)));

        // ============= LAPTOPS =============
        products.add(new Product(11, "MacBook Air M3 15-inch",
            "Apple M3 chip with 8-core CPU and 10-core GPU, 16GB unified memory, 512GB SSD, 15.3-inch Liquid Retina display, 18-hour battery life, MagSafe charging.",
            1299.99, 1499.99,
            "/img/prod_30.jpg",
            "Laptops", 4.8, 11200, true,
            "Apple", "1 Year Apple Warranty", "M3 Chip | 15.3-inch Retina | 18hr Battery | 16GB RAM | Fanless Design | MagSafe", true, hoursFromNow(7)));

        products.add(new Product(12, "Dell XPS 15 OLED",
            "13th Gen Intel Core i9, NVIDIA RTX 4070, 32GB DDR5, 1TB SSD, 15.6-inch 3.5K OLED InfinityEdge display, CNC machined aluminum.",
            1799.99, 2199.99,
            "/img/prod_33.jpg",
            "Laptops", 4.6, 5600, true,
            "Dell", "1 Year Dell Premium Support", "i9 13th Gen | RTX 4070 | 3.5K OLED | 32GB DDR5 | 1TB SSD | Thunderbolt 4", false, hoursFromNow(15)));

        products.add(new Product(13, "ASUS ROG Strix G16 Gaming",
            "Intel Core i9-13980HX, NVIDIA RTX 4070, 16GB DDR5, 1TB SSD, 16-inch QHD+ 240Hz, per-key RGB keyboard, MUX Switch, Wi-Fi 6E.",
            1499.99, 1899.99,
            "/img/prod_17.png",
            "Laptops", 4.5, 7800, true,
            "ASUS", "2 Year ASUS Warranty", "i9-13980HX | RTX 4070 | 240Hz QHD+ | Per-Key RGB | MUX Switch | Wi-Fi 6E", false, 0));

        products.add(new Product(14, "HP Spectre x360 14",
            "Intel Core Ultra 7, Intel Arc graphics, 16GB LPDDR5x, 1TB SSD, 14-inch 2.8K OLED touchscreen, 360-degree hinge, stylus included.",
            1399.99, 1699.99,
            "/img/prod_41.png",
            "Laptops", 4.6, 4300, true,
            "HP", "1 Year HP Warranty", "Core Ultra 7 | 2.8K OLED | 360° Hinge | Stylus | 16GB LPDDR5x | Thunderbolt 4", true, hoursFromNow(9)));

        products.add(new Product(15, "Lenovo ThinkPad X1 Carbon Gen 11",
            "13th Gen Intel Core i7, 16GB LPDDR5, 512GB SSD, 14-inch 2.8K OLED, fingerprint reader, IR camera, MIL-STD 810H tested.",
            1599.99, 1899.99,
            "/img/prod_64.png",
            "Laptops", 4.7, 3900, true,
            "Lenovo", "3 Year Lenovo Warranty", "i7 13th Gen | 2.8K OLED | 1.12kg | MIL-STD | Fingerprint | IR Camera", false, hoursFromNow(20)));

        // ============= FASHION =============
        products.add(new Product(16, "Nike Air Max 270 React",
            "Lightweight and responsive Nike React foam, Max Air 270 unit for incredible all-day comfort, breathable mesh upper, rubber outsole for traction.",
            129.99, 159.99,
            "/img/prod_18.png",
            "Fashion", 4.5, 12300, true,
            "Nike", "6 Month Warranty", "React Foam | Air Max 270 | Breathable Mesh | Lightweight | All-Day Comfort", false, 0));

        products.add(new Product(17, "Levi's 501 Original Fit Jeans",
            "The original straight fit jean. Button fly, sits at waist, regular through thigh, straight leg. 100% cotton denim, iconic back patch.",
            59.99, 79.99,
            "/img/prod_5.jpg",
            "Fashion", 4.6, 34500, true,
            "Levi's", "30 Day Exchange", "100% Cotton | Button Fly | Original Fit | Iconic 501 Cut | Durable Denim", false, 0));

        products.add(new Product(18, "Ray-Ban Aviator Classic",
            "Original aviator shape, crystal green G-15 lenses, gold-tone metal frame, 100% UV protection, iconic teardrop shape since 1937.",
            154.00, 178.00,
            "/img/prod_44.png",
            "Fashion", 4.7, 28900, true,
            "Ray-Ban", "2 Year Ray-Ban Warranty", "G-15 Crystal Lens | 100% UV Protection | Gold Frame | Iconic Aviator | Since 1937", false, hoursFromNow(24)));

        products.add(new Product(19, "Adidas Ultraboost Light Running Shoes",
            "Light BOOST midsole (30% lighter), Continental rubber outsole, Primeknit+ upper, Torsion System, Linear Energy Push for responsive running.",
            159.99, 189.99,
            "/img/prod_2.png",
            "Fashion", 4.6, 8700, true,
            "Adidas", "6 Month Warranty", "Light BOOST | Primeknit+ | Continental Rubber | 30% Lighter | Responsive Cushioning", true, hoursFromNow(6)));

        products.add(new Product(20, "Tommy Hilfiger Classic Polo",
            "Regular fit polo shirt, signature Tommy Hilfiger flag logo on chest, ribbed collar and cuffs, side vents, 100% premium cotton pique.",
            49.99, 69.99,
            "/img/prod_26.png",
            "Fashion", 4.4, 15600, true,
            "Tommy Hilfiger", "30 Day Return", "100% Cotton Pique | Classic Fit | Signature Flag | Ribbed Collar | Side Vents", false, 0));

        // ============= HOME & KITCHEN =============
        products.add(new Product(21, "Dyson V15 Detect Absolute",
            "Laser reveals microscopic dust, piezo sensor counts and sizes particles, HEPA filtration, up to 60 min runtime, LCD screen shows real-time particle count.",
            649.99, 749.99,
            "/img/prod_14.png",
            "Home & Kitchen", 4.7, 9800, true,
            "Dyson", "2 Year Dyson Warranty", "Laser Detection | Piezo Sensor | HEPA Filtration | 60min Runtime | LCD Display", true, hoursFromNow(5)));

        products.add(new Product(22, "Instant Pot Duo 7-in-1 Pressure Cooker",
            "7 functions: pressure cooker, slow cooker, rice cooker, steamer, sauté pan, yogurt maker, warmer. 6 Qt capacity, 13 one-touch programs.",
            79.99, 119.99,
            "/img/prod_19.jpg",
            "Home & Kitchen", 4.8, 156000, true,
            "Instant Pot", "1 Year Warranty", "7-in-1 | 13 Programs | 6 Qt | Stainless Steel | Energy Efficient | Easy Clean", false, 0));

        products.add(new Product(23, "iRobot Roomba j7+ Robot Vacuum",
            "PrecisionVision Navigation identifies and avoids obstacles, self-emptying base, 3-stage cleaning, compatible with Alexa and Google Home, smart mapping.",
            599.99, 799.99,
            "/img/prod_55.png",
            "Home & Kitchen", 4.5, 12400, true,
            "iRobot", "1 Year iRobot Warranty", "PrecisionVision | Self-Emptying | Smart Mapping | Alexa Compatible | 3-Stage Clean", false, hoursFromNow(12)));

        products.add(new Product(24, "KitchenAid Artisan Stand Mixer",
            "5 Qt stainless steel bowl, 10 speeds, 325W motor, tilt-head design, includes flat beater, dough hook, wire whip. 15+ optional attachments available.",
            329.99, 449.99,
            "/img/prod_3.png",
            "Home & Kitchen", 4.8, 87000, true,
            "KitchenAid", "Hassle-Free Replacement", "5 Qt Bowl | 10 Speeds | 325W Motor | Tilt-Head | 15+ Attachments | Made in USA", false, 0));

        products.add(new Product(25, "Philips Air Fryer XXL Premium",
            "Fat Removal technology, Rapid Air circulation, 3lb/7qt capacity, digital touchscreen, 5 one-touch presets, dishwasher safe basket, keep warm function.",
            199.99, 279.99,
            "/img/prod_60.png",
            "Home & Kitchen", 4.6, 23400, true,
            "Philips", "2 Year Philips Warranty", "Fat Removal Tech | Rapid Air | 7qt Capacity | Digital Touch | Dishwasher Safe | 5 Presets", true, hoursFromNow(8)));

        // ============= BOOKS =============
        products.add(new Product(26, "Atomic Habits by James Clear",
            "An easy and proven way to build good habits and break bad ones. Over 15 million copies sold worldwide. Practical strategies for forming good habits.",
            11.99, 16.99,
            "/img/prod_53.jpg",
            "Books", 4.8, 245000, true,
            "Penguin Random House", "Replace if Damaged", "Bestseller | Self-Help | Habit Formation | 15M+ Copies Sold | Practical Tips", false, 0));

        products.add(new Product(27, "The Psychology of Money by Morgan Housel",
            "Timeless lessons on wealth, greed, and happiness. 19 short stories exploring the ways people think about money. New York Times bestseller.",
            14.99, 19.99,
            "/img/prod_10.jpg",
            "Books", 4.7, 98000, true,
            "Harriman House", "Replace if Damaged", "NYT Bestseller | Finance | 19 Stories | Wealth Psychology | Over 4M Sold", false, 0));

        products.add(new Product(28, "Sapiens: A Brief History of Humankind",
            "By Yuval Noah Harari. Explores the history of our species from the Stone Age to the Silicon Age. International bestseller translated into 65 languages.",
            14.99, 22.99,
            "/img/prod_29.jpg",
            "Books", 4.7, 134000, true,
            "Harper Perennial", "Replace if Damaged", "International Bestseller | 65 Languages | Human History | Yuval Noah Harari | Nonfiction", false, 0));

        products.add(new Product(29, "Python Crash Course, 3rd Edition",
            "A hands-on, project-based introduction to Python programming. Bestselling Python book. Covers fundamentals, data visualization, web apps, and deployment.",
            31.99, 45.99,
            "/img/prod_38.png",
            "Books", 4.7, 18700, true,
            "No Starch Press", "Replace if Damaged", "Bestselling Python Book | 3rd Edition | Projects | Data Science | Web Apps | Beginner Friendly", false, 0));

        products.add(new Product(30, "Ikigai: The Japanese Secret to a Long and Happy Life",
            "Uncover your personal ikigai and find purpose, satisfaction, and lasting happiness. Stories of centenarians from Ogimi, Japan's Village of Longevity.",
            9.99, 14.99,
            "/img/prod_39.jpg",
            "Books", 4.5, 76000, true,
            "Penguin", "Replace if Damaged", "Japanese Philosophy | Purpose | Longevity | Happiness | 10M+ Copies Worldwide", false, 0));

        // ============= SPORTS & FITNESS =============
        products.add(new Product(31, "Apple Watch Series 9 GPS 45mm",
            "S9 SiP chip, Double Tap gesture, always-on Retina display, blood oxygen sensor, ECG app, crash detection, carbon neutral options, watchOS 10.",
            399.99, 429.99,
            "/img/prod_46.png",
            "Sports & Fitness", 4.7, 14500, true,
            "Apple", "1 Year Apple Warranty", "S9 Chip | Double Tap | Blood Oxygen | ECG | Always-On | Crash Detection", true, hoursFromNow(6)));

        products.add(new Product(32, "Fitbit Charge 6",
            "Built-in GPS, heart rate monitoring, stress management, sleep tracking, 7-day battery life, Google Wallet, Google Maps, YouTube Music controls.",
            139.99, 159.99,
            "/img/prod_4.png",
            "Sports & Fitness", 4.4, 21000, true,
            "Fitbit", "1 Year Fitbit Warranty", "Built-in GPS | Heart Rate | 7-Day Battery | Google Wallet | Stress Tracking | Sleep Score", false, 0));

        products.add(new Product(33, "Bowflex SelectTech 552 Dumbbells",
            "Adjustable from 5 to 52.5 lbs, replaces 15 sets of weights, dial system for quick changes, durable construction, compact design saves space.",
            329.99, 429.99,
            "/img/prod_62.png",
            "Sports & Fitness", 4.6, 34000, true,
            "Bowflex", "2 Year Bowflex Warranty", "5-52.5 lbs | Replaces 15 Pairs | Quick Dial | Compact | Durable Steel | Space Saver", false, hoursFromNow(16)));

        products.add(new Product(34, "Yoga Mat Premium 6mm TPE",
            "Non-slip texture on both sides, eco-friendly TPE material, 72x24 inches, alignment lines, lightweight and portable, includes carrying strap.",
            29.99, 49.99,
            "/img/prod_15.png",
            "Sports & Fitness", 4.5, 45000, true,
            "Manduka", "Lifetime Guarantee", "Non-Slip | Eco-Friendly TPE | 6mm Thick | Alignment Lines | Carrying Strap | 72x24in", false, 0));

        products.add(new Product(35, "Garmin Forerunner 265",
            "Bright AMOLED touchscreen, advanced training metrics, running dynamics, heart rate zones, daily training readiness, 13-day battery in smartwatch mode.",
            399.99, 449.99,
            "/img/prod_52.png",
            "Sports & Fitness", 4.7, 6700, true,
            "Garmin", "1 Year Garmin Warranty", "AMOLED | Running Dynamics | 13-Day Battery | Training Readiness | HR Zones | GPS", true, hoursFromNow(10)));

        // ============= APPLIANCES =============
        products.add(new Product(36, "Samsung French Door Refrigerator 28 Cu Ft",
            "28 cu ft capacity, Twin Cooling Plus, ice maker, fingerprint resistant finish, LED lighting, adjustable shelves, Energy Star certified.",
            1399.99, 1799.99,
            "/img/prod_56.png",
            "Appliances", 4.5, 7800, true,
            "Samsung", "1 Year Samsung Warranty", "28 Cu Ft | Twin Cooling Plus | Ice Maker | Energy Star | Fingerprint Resistant | LED Display", false, hoursFromNow(24)));

        products.add(new Product(37, "LG Front Load Washer 5.0 Cu Ft",
            "5.0 cu ft mega capacity, TurboWash 360 cleans in under 30 min, Steam technology, AI DD, Smart Wi-Fi enabled, Allergiene cycle, Energy Star.",
            849.99, 1099.99,
            "/img/prod_11.png",
            "Appliances", 4.6, 5400, true,
            "LG", "2 Year LG Warranty", "5.0 Cu Ft | TurboWash 360 | AI DD | Steam | Smart Wi-Fi | Allergiene | Energy Star", false, 0));

        products.add(new Product(38, "Breville Barista Express Espresso Machine",
            "Integrated conical burr grinder, dose control grinding, optimal water pressure, steam wand for microfoam, PID temperature control, 2-cup brewing.",
            599.99, 749.99,
            "/img/prod_12.png",
            "Appliances", 4.6, 19800, true,
            "Breville", "2 Year Breville Warranty", "Burr Grinder | PID Temp Control | Microfoam | Dose Control | 15 Bar | Stainless Steel", true, hoursFromNow(7)));

        products.add(new Product(39, "Dyson Purifier Hot+Cool",
            "HEPA H13 + activated carbon filtration, captures 99.97% of allergens, purifies, heats and cools, Air Multiplier technology, LCD real-time display.",
            549.99, 699.99,
            "/img/prod_63.png",
            "Appliances", 4.5, 8900, true,
            "Dyson", "2 Year Dyson Warranty", "HEPA H13 | Heats & Cools | 99.97% Allergens | LCD Display | Air Multiplier | Auto Mode", false, hoursFromNow(14)));

        products.add(new Product(40, "Panasonic Microwave Oven Inverter 1.6 Cu Ft",
            "Inverter Technology for even cooking, 1250W, sensor cooking, genius sensor for auto cook, 14 auto cook presets, popcorn button, quick 30 sec.",
            179.99, 229.99,
            "/img/prod_31.png",
            "Appliances", 4.5, 12300, true,
            "Panasonic", "1 Year Panasonic Warranty", "Inverter Tech | 1250W | Sensor Cook | 14 Presets | 1.6 Cu Ft | Even Cooking", false, 0));

        // ============= BEAUTY & GROOMING =============
        products.add(new Product(41, "Dyson Airwrap Multi-Styler Complete",
            "Coanda airflow technology, style and dry simultaneously, 6 attachments for different hair types, intelligent heat control, no extreme heat damage.",
            499.99, 599.99,
            "/img/prod_6.png",
            "Beauty & Grooming", 4.6, 34500, true,
            "Dyson", "2 Year Dyson Warranty", "Coanda Airflow | 6 Attachments | No Extreme Heat | Multi-Styler | Volume + Curl", true, hoursFromNow(9)));

        products.add(new Product(42, "Philips Norelco Shaver 9000 Prestige",
            "NanoTech precision blades, SkinIQ technology adapts to skin, Qi wireless charging, wet and dry use, 60 min cordless runtime, travel case.",
            249.99, 299.99,
            "/img/prod_59.png",
            "Beauty & Grooming", 4.5, 8900, true,
            "Philips", "2 Year Philips Warranty", "NanoTech Blades | SkinIQ | Qi Charging | 60min Runtime | Wet & Dry | Travel Case", false, 0));

        products.add(new Product(43, "Olaplex Hair Repair Treatment Set",
            "No.3, No.4, No.5 trio. Bond-building technology repairs and strengthens damaged hair. Sulfate-free, paraben-free, color safe, vegan formula.",
            84.00, 99.00,
            "/img/prod_54.png",
            "Beauty & Grooming", 4.5, 56000, true,
            "Olaplex", "Genuine Product Guarantee", "Bond-Building | Sulfate-Free | Repairs Damage | Color Safe | Vegan | No.3+4+5 Set", false, hoursFromNow(18)));

        products.add(new Product(44, "The Ordinary AHA 30% + BHA 2% Peeling Solution",
            "10-minute exfoliating facial for textured skin. Alpha and Beta Hydroxy Acids for radiant, clear skin. Vegan, cruelty-free, affordable skincare.",
            7.90, 12.50,
            "/img/prod_1.png",
            "Beauty & Grooming", 4.4, 89000, true,
            "The Ordinary", "Sealed Product", "AHA 30% + BHA 2% | 10-Min Treatment | Exfoliating | Vegan | Cruelty-Free | Clinical", false, 0));

        products.add(new Product(45, "MAC Ruby Woo Lipstick",
            "Iconic matte vivid blue-red lipstick. Retro Matte finish. High color payoff, long-wearing, intensely pigmented. Fashion icon since 1999.",
            21.00, 23.00,
            "/img/prod_43.png",
            "Beauty & Grooming", 4.6, 42000, true,
            "MAC", "Genuine Product", "Retro Matte | Vivid Blue-Red | Long-Wearing | High Pigment | Iconic Shade | Since 1999", false, 0));

        // ============= TOYS & GAMES =============
        products.add(new Product(46, "LEGO Star Wars Millennium Falcon 75375",
            "Buildable Millennium Falcon model with rotating gunner seat, spring-loaded shooters, boarding ramp, cockpit for 2 minifigures, includes Han Solo, Chewbacca.",
            79.99, 99.99,
            "/img/prod_48.png",
            "Toys & Games", 4.8, 12300, true,
            "LEGO", "Manufacturer Quality Guarantee", "921 Pieces | Han Solo + Chewbacca | Spring Shooters | Boarding Ramp | Ages 10+", false, hoursFromNow(12)));

        products.add(new Product(47, "Nintendo Switch OLED Model",
            "7-inch OLED screen, wide adjustable stand, wired LAN port, 64GB internal storage, enhanced audio, Joy-Con controllers, play on TV or handheld.",
            329.99, 349.99,
            "/img/prod_34.png",
            "Toys & Games", 4.8, 67000, true,
            "Nintendo", "1 Year Nintendo Warranty", "7-inch OLED | 64GB | Wide Stand | Enhanced Audio | TV + Handheld | LAN Port", false, 0));

        products.add(new Product(48, "Monopoly: Classic Board Game",
            "The classic property trading game. Buy, sell, and scheme your way to riches. For 2-8 players, ages 8+. Includes updated Community Chest cards.",
            19.99, 24.99,
            "/img/prod_57.png",
            "Toys & Games", 4.6, 98000, true,
            "Hasbro", "Manufacturer Guarantee", "Classic Game | 2-8 Players | Ages 8+ | Property Trading | Updated Cards | Family Fun", false, 0));

        products.add(new Product(49, "DJI Mini 3 Pro Drone",
            "Under 249g, 4K/60fps video, 48MP photo, tri-directional obstacle sensing, 34-min flight time, true vertical shooting, ActiveTrack 5.0.",
            669.99, 759.99,
            "/img/prod_51.png",
            "Toys & Games", 4.6, 8700, true,
            "DJI", "1 Year DJI Warranty", "Under 249g | 4K/60fps | 48MP | 34min Flight | Obstacle Sensing | ActiveTrack 5.0", true, hoursFromNow(5)));

        products.add(new Product(50, "Rubik's Cube Speed Edition 3x3",
            "Official Rubik's speed cube. Magnets for precise alignment, tensioning system for customization, smooth corner cutting, competition ready.",
            12.99, 14.99,
            "/img/prod_25.png",
            "Toys & Games", 4.4, 23000, true,
            "Rubik's", "Quality Guarantee", "Magnetic | Speed Cube | Smooth Turning | Tensioning System | Competition Ready | 3x3", false, 0));

        // ============= GROCERY =============
        products.add(new Product(51, "Nespresso Vertuo Capsules Variety Pack",
            "30 capsules, 6 different blends: Stormio, Odacio, Melozio, Alto Dolce, Hazelino, Chiaro. Rich crema, 100% sustainably sourced coffee.",
            34.99, 42.99,
            "/img/prod_50.png",
            "Grocery", 4.6, 45000, true,
            "Nespresso", "Freshness Guarantee", "30 Capsules | 6 Blends | Rich Crema | 100% Sustainable | Aluminum Recyclable", false, 0));

        products.add(new Product(52, "Organic Green Tea Collection - 100 Bags",
            "Premium organic green tea, USDA certified, non-GMO, 100 individually wrapped bags, includes Matcha, Jasmine, Sencha, and Mint varieties.",
            18.99, 24.99,
            "/img/prod_9.png",
            "Grocery", 4.5, 34000, true,
            "Twinings", "Freshness Sealed", "USDA Organic | 100 Bags | 4 Varieties | Non-GMO | Individually Wrapped | Antioxidant Rich", false, 0));

        products.add(new Product(53, "Ghirardelli Premium Chocolate Assortment",
            "Premium chocolate squares assortment. Includes Milk Chocolate Caramel, Dark Chocolate Sea Salt, and Intense Dark 72% Cacao. 23.8oz gift box.",
            24.99, 32.99,
            "/img/prod_7.png",
            "Grocery", 4.7, 28000, true,
            "Ghirardelli", "Freshness Guarantee", "Premium Chocolate | 3 Varieties | Gift Box | 23.8oz | San Francisco Since 1852", false, hoursFromNow(20)));

        products.add(new Product(54, "KIND Bars Variety Pack - 24 Count",
            "Gluten free, low glycemic index, Non-GMO, 5g sugar or less, wholesome ingredients you can see and pronounce. 8 delicious flavors.",
            22.99, 29.99,
            "/img/prod_47.png",
            "Grocery", 4.5, 67000, true,
            "KIND", "Freshness Guarantee", "24 Pack | Gluten Free | Non-GMO | Low Sugar | 8 Flavors | Wholesome Ingredients", false, 0));

        products.add(new Product(55, "Manuka Honey UMF 15+ (500g)",
            "Genuine UMF certified Manuka honey from New Zealand. UMF 15+/MGO 514+, raw, unpasteurized. Supports immunity and wellness naturally.",
            49.99, 64.99,
            "/img/prod_58.png",
            "Grocery", 4.7, 15600, true,
            "Comvita", "UMF Certified Authentic", "UMF 15+ | MGO 514+ | Raw | Unpasteurized | New Zealand | 500g | Immune Support", true, hoursFromNow(15)));

        // ============= FURNITURE =============
        products.add(new Product(56, "Herman Miller Aeron Ergonomic Chair",
            "Size B medium, graphite frame, PostureFit SL support, 8Z Pellicle mesh, fully adjustable arms, tilt limiter, 12-year warranty.",
            1395.00, 1695.00,
            "/img/prod_24.png",
            "Furniture", 4.8, 12300, true,
            "Herman Miller", "12 Year Warranty", "PostureFit SL | 8Z Pellicle | Fully Adjustable | Breathable Mesh | Made in USA | Ergonomic", false, hoursFromNow(48)));

        products.add(new Product(57, "IKEA KALLAX Shelf Unit 4x4",
            "Versatile shelving unit that works as room divider, display shelf, or storage. 16 compartments. Compatible with KALLAX inserts, boxes and baskets.",
            149.99, 169.99,
            "/img/prod_27.png",
            "Furniture", 4.4, 34000, true,
            "IKEA", "IKEA 365 Day Return", "4x4 Compartments | Room Divider | Particle Board | Stackable | White | 147x147cm", false, 0));

        products.add(new Product(58, "Zinus Memory Foam Mattress 12-inch Queen",
            "12-inch green tea infused memory foam, CertiPUR-US certified, medium firm, pressure relieving, shipped compressed in a box, 100-night trial.",
            349.99, 499.99,
            "/img/prod_40.png",
            "Furniture", 4.5, 156000, true,
            "Zinus", "10 Year Zinus Warranty", "12-inch | Green Tea Foam | CertiPUR-US | Queen | 100-Night Trial | Bed-in-Box", true, hoursFromNow(10)));

        products.add(new Product(59, "Mid-Century Modern Coffee Table Walnut",
            "Solid walnut wood top with tapered legs, retro mid-century design, 48x24x18 inches, easy assembly, matches any living room decor.",
            199.99, 279.99,
            "/img/prod_20.png",
            "Furniture", 4.3, 6700, true,
            "Walker Edison", "1 Year Warranty", "Solid Walnut | Mid-Century | 48x24x18in | Tapered Legs | Easy Assembly | Retro Design", false, 0));

        products.add(new Product(60, "Standing Desk Electric Adjustable 55-inch",
            "Electric dual motor, 55x28 inch desktop, height adjustable 28-47 inches, memory presets, cable management tray, anti-collision technology, 300lb capacity.",
            379.99, 549.99,
            "/img/prod_13.png",
            "Furniture", 4.6, 23400, true,
            "FlexiSpot", "5 Year FlexiSpot Warranty", "Dual Motor | Memory Presets | Anti-Collision | 300lb Capacity | Cable Tray | 28-47in Height", false, hoursFromNow(22)));

        // ============= AUTOMOTIVE =============
        products.add(new Product(61, "Garmin DriveSmart 76 GPS Navigator",
            "7-inch display with edge-to-edge screen, voice-activated navigation, Bluetooth calling, real-time traffic updates, built-in Alexa.",
            279.99, 329.99,
            "/img/prod_28.png",
            "Automotive", 4.5, 8900, true,
            "Garmin", "1 Year Garmin Warranty", "7-inch Display | Voice Activated | Bluetooth | Live Traffic | Built-in Alexa | Trip Planner", false, 0));

        products.add(new Product(62, "NOCO Boost Plus GB40 Jump Starter",
            "1000 Amp 12-volt UltraSafe lithium jump starter, starts up to 6L gas and 3L diesel engines, built-in LED flashlight, USB powerbank, spark-proof.",
            99.99, 124.95,
            "/img/prod_49.png",
            "Automotive", 4.7, 145000, true,
            "NOCO", "1 Year NOCO Warranty", "1000 Amp | 12V Lithium | Spark-Proof | USB Power | LED Flashlight | 6L Gas / 3L Diesel", true, hoursFromNow(6)));

        products.add(new Product(63, "Chemical Guys Complete Car Wash Kit",
            "16 pieces: foam cannon, microfiber towels, brushes, wash mitt, tire shine, glass cleaner, interior detailer, clay bar, and bucket.",
            89.99, 129.99,
            "/img/prod_65.png",
            "Automotive", 4.5, 34000, true,
            "Chemical Guys", "Satisfaction Guarantee", "16-Piece Kit | Foam Cannon | Clay Bar | Microfiber | Interior+Exterior | Professional Grade", false, 0));

        products.add(new Product(64, "Vantrue N4 3-Channel Dash Cam",
            "Front + inside + rear camera, 4K front resolution, infrared night vision, 24hr parking mode, GPS, super capacitor, 256GB support, loop recording.",
            249.99, 299.99,
            "/img/prod_23.png",
            "Automotive", 4.5, 12300, true,
            "Vantrue", "1 Year Vantrue Warranty", "3-Channel | 4K Front | IR Night Vision | 24hr Parking | GPS | 256GB Support | Loop Record", false, hoursFromNow(30)));

        products.add(new Product(65, "Michelin CrossClimate 2 Tires (Set of 4)",
            "All-weather performance tire, 60,000 mile warranty, 3PMSF winter certified, excellent wet/dry grip, Flex-Ice 2.0 compound, quiet comfortable ride.",
            599.96, 719.96,
            "/img/prod_32.png",
            "Automotive", 4.6, 8700, true,
            "Michelin", "60,000 Mile Warranty", "All-Weather | 3PMSF Certified | 60K Mile | Flex-Ice 2.0 | Wet & Dry Grip | Set of 4", false, 0));
    }

    public List<Product> getAll() { return new ArrayList<>(products); }

    public Product getById(int id) {
        return products.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    public List<Product> getByCategory(String category) {
        return products.stream()
            .filter(p -> p.getCategory().equalsIgnoreCase(category))
            .collect(Collectors.toList());
    }

    public List<Product> search(String query) {
        String lq = query.toLowerCase();
        return products.stream()
            .filter(p -> p.getName().toLowerCase().contains(lq) ||
                         p.getDescription().toLowerCase().contains(lq) ||
                         p.getCategory().toLowerCase().contains(lq) ||
                         (p.getBrand() != null && p.getBrand().toLowerCase().contains(lq)))
            .collect(Collectors.toList());
    }

    public List<Product> getAllSortedByPrice() {
        return products.stream()
            .sorted(Comparator.comparingDouble(Product::getPrice))
            .collect(Collectors.toList());
    }
}
