import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import data.ProductRepository;
import models.Product;
import services.CartService;
import views.HtmlTemplate;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

public class StealDealServer {

    private static final int PORT = 8080;
    private static final ProductRepository productRepo = ProductRepository.getInstance();
    private static final CartService cartService = CartService.getInstance();

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);

        server.createContext("/", new HomeHandler());
        server.createContext("/api/products", new ProductsHandler());
        server.createContext("/api/cart", new CartHandler());
        server.createContext("/api/cart/add", new CartAddHandler());
        server.createContext("/api/cart/remove", new CartRemoveHandler());
        server.createContext("/api/cart/update", new CartUpdateHandler());
        server.createContext("/api/checkout", new CheckoutHandler());
        server.createContext("/img/", new ImgHandler());

        server.setExecutor(java.util.concurrent.Executors.newFixedThreadPool(10));
        server.start();

        System.out.println("===========================================");
        System.out.println("  ⚡ Steal Deal Server Started!");
        System.out.println("  🌐 http://localhost:" + PORT);
        System.out.println("  📦 " + productRepo.getAll().size() + " products loaded");
        System.out.println("  🛒 Cart service ready");
        System.out.println("  💳 Payment gateway ready");
        System.out.println("===========================================");
        System.out.println("  Press Ctrl+C to stop the server");
    }

    // ===== HANDLERS =====

    static class HomeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"GET".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "text/plain", "Method Not Allowed");
                return;
            }
            String html = HtmlTemplate.getHomePage();
            sendResponse(exchange, 200, "text/html; charset=UTF-8", html);
        }
    }

    static class ProductsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"GET".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "application/json", "{\"error\":\"Method Not Allowed\"}");
                return;
            }

            Map<String, String> params = parseQueryParams(exchange.getRequestURI().getQuery());
            String query = params.getOrDefault("q", "");
            String category = params.getOrDefault("category", "");
            String sort = params.getOrDefault("sort", "");

            List<Product> results;

            if (!query.isEmpty() && !category.isEmpty()) {
                results = productRepo.search(query).stream()
                    .filter(p -> p.getCategory().equalsIgnoreCase(category))
                    .collect(Collectors.toList());
            } else if (!query.isEmpty()) {
                results = productRepo.search(query);
            } else if (!category.isEmpty()) {
                results = productRepo.getByCategory(category);
            } else {
                results = productRepo.getAll();
            }

            // Sort by price if requested
            if ("price_asc".equals(sort)) {
                results = results.stream()
                    .sorted(Comparator.comparingDouble(Product::getPrice))
                    .collect(Collectors.toList());
            } else if ("price_desc".equals(sort)) {
                results = results.stream()
                    .sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                    .collect(Collectors.toList());
            }

            String json = "[" + results.stream()
                .map(Product::toJson)
                .collect(Collectors.joining(",")) + "]";

            sendResponse(exchange, 200, "application/json", json);
        }
    }

    static class CartHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"GET".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "application/json", "{\"error\":\"Method Not Allowed\"}");
                return;
            }
            Map<String, String> params = parseQueryParams(exchange.getRequestURI().getQuery());
            String sessionId = params.getOrDefault("sessionId", "default");
            String json = cartService.getCartJson(sessionId);
            sendResponse(exchange, 200, "application/json", json);
        }
    }

    static class CartAddHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "application/json", "{\"error\":\"Method Not Allowed\"}");
                return;
            }
            Map<String, String> params = parseFormData(exchange);
            String sessionId = params.getOrDefault("sessionId", "default");
            int productId = Integer.parseInt(params.getOrDefault("productId", "0"));
            int quantity = Integer.parseInt(params.getOrDefault("quantity", "1"));

            cartService.addToCart(sessionId, productId, quantity);
            String json = cartService.getCartJson(sessionId);
            sendResponse(exchange, 200, "application/json", json);
        }
    }

    static class CartRemoveHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "application/json", "{\"error\":\"Method Not Allowed\"}");
                return;
            }
            Map<String, String> params = parseFormData(exchange);
            String sessionId = params.getOrDefault("sessionId", "default");
            int productId = Integer.parseInt(params.getOrDefault("productId", "0"));

            cartService.removeFromCart(sessionId, productId);
            String json = cartService.getCartJson(sessionId);
            sendResponse(exchange, 200, "application/json", json);
        }
    }

    static class CartUpdateHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "application/json", "{\"error\":\"Method Not Allowed\"}");
                return;
            }
            Map<String, String> params = parseFormData(exchange);
            String sessionId = params.getOrDefault("sessionId", "default");
            int productId = Integer.parseInt(params.getOrDefault("productId", "0"));
            int quantity = Integer.parseInt(params.getOrDefault("quantity", "1"));

            cartService.updateQuantity(sessionId, productId, quantity);
            String json = cartService.getCartJson(sessionId);
            sendResponse(exchange, 200, "application/json", json);
        }
    }

    static class CheckoutHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "application/json", "{\"error\":\"Method Not Allowed\"}");
                return;
            }
            Map<String, String> params = parseFormData(exchange);
            String sessionId = params.getOrDefault("sessionId", "default");
            String cardName = params.getOrDefault("cardName", "");
            String cardNumber = params.getOrDefault("cardNumber", "");
            String expiry = params.getOrDefault("expiry", "");
            String cvv = params.getOrDefault("cvv", "");
            String address = params.getOrDefault("address", "");

            // Basic validation
            if (cardName.isEmpty() || cardNumber.isEmpty() || expiry.isEmpty() || cvv.isEmpty() || address.isEmpty()) {
                sendResponse(exchange, 400, "application/json",
                    "{\"success\":false,\"message\":\"All payment fields are required\"}");
                return;
            }

            double total = cartService.getCartTotal(sessionId);
            int itemCount = cartService.getCartCount(sessionId);

            if (itemCount == 0) {
                sendResponse(exchange, 400, "application/json",
                    "{\"success\":false,\"message\":\"Your cart is empty\"}");
                return;
            }

            // Generate order ID
            String orderId = "SD-" + System.currentTimeMillis() % 1000000;

            // Clear cart after successful checkout
            cartService.clearCart(sessionId);

            String json = String.format(
                "{\"success\":true,\"orderId\":\"%s\",\"total\":%.2f,\"items\":%d,\"message\":\"Order placed successfully!\"}",
                orderId, total, itemCount
            );
            sendResponse(exchange, 200, "application/json", json);
        }
    }

    static class ImgHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"GET".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "text/plain", "Method Not Allowed");
                return;
            }
            String path = exchange.getRequestURI().getPath();
            File file = new File("src" + path);
            if (!file.exists()) {
                sendResponse(exchange, 404, "text/plain", "Not Found");
                return;
            }
            String mime = "application/octet-stream";
            if (path.endsWith(".png")) mime = "image/png";
            else if (path.endsWith(".jpg") || path.endsWith(".jpeg")) mime = "image/jpeg";
            else if (path.endsWith(".gif")) mime = "image/gif";
            else if (path.endsWith(".svg")) mime = "image/svg+xml";
            else if (path.endsWith(".webp")) mime = "image/webp";
            
            try (InputStream is = new FileInputStream(file)) {
                byte[] magic = new byte[4];
                if (is.read(magic) == 4) {
                    if (magic[0] == (byte)0x89 && magic[1] == (byte)0x50 && magic[2] == (byte)0x4e && magic[3] == (byte)0x47) {
                        mime = "image/png";
                    } else if (magic[0] == (byte)0xFF && magic[1] == (byte)0xD8) {
                        mime = "image/jpeg";
                    }
                }
            } catch (Exception e) {}
            
            exchange.getResponseHeaders().add("Content-Type", mime);
            exchange.getResponseHeaders().add("Cache-Control", "public, max-age=86400");
            exchange.sendResponseHeaders(200, file.length());
            try (OutputStream os = exchange.getResponseBody();
                 InputStream is = new FileInputStream(file)) {
                byte[] buffer = new byte[4096];
                int count;
                while ((count = is.read(buffer)) != -1) {
                    os.write(buffer, 0, count);
                }
            }
        }
    }

    // ===== UTILITIES =====

    private static void sendResponse(HttpExchange exchange, int statusCode,
                                      String contentType, String body) throws IOException {
        exchange.getResponseHeaders().add("Content-Type", contentType);
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }

    private static Map<String, String> parseQueryParams(String query) {
        Map<String, String> params = new HashMap<>();
        if (query == null || query.isEmpty()) return params;
        for (String pair : query.split("&")) {
            String[] kv = pair.split("=", 2);
            if (kv.length == 2) {
                params.put(
                    URLDecoder.decode(kv[0], StandardCharsets.UTF_8),
                    URLDecoder.decode(kv[1], StandardCharsets.UTF_8)
                );
            }
        }
        return params;
    }

    private static Map<String, String> parseFormData(HttpExchange exchange) throws IOException {
        String body;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8))) {
            body = reader.lines().collect(Collectors.joining());
        }
        return parseQueryParams(body);
    }
}
