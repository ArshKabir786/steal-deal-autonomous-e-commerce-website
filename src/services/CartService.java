package services;

import models.CartItem;
import models.Product;
import data.ProductRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class CartService {
    private static CartService instance;
    private final ConcurrentHashMap<String, List<CartItem>> carts;

    private CartService() {
        carts = new ConcurrentHashMap<>();
    }

    public static synchronized CartService getInstance() {
        if (instance == null) {
            instance = new CartService();
        }
        return instance;
    }

    public synchronized void addToCart(String sessionId, int productId, int quantity) {
        List<CartItem> cart = carts.computeIfAbsent(sessionId, k -> new ArrayList<>());
        Product product = ProductRepository.getInstance().getById(productId);
        if (product == null) return;

        for (CartItem item : cart) {
            if (item.getProduct().getId() == productId) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        cart.add(new CartItem(product, quantity));
    }

    public synchronized void removeFromCart(String sessionId, int productId) {
        List<CartItem> cart = carts.get(sessionId);
        if (cart != null) {
            cart.removeIf(item -> item.getProduct().getId() == productId);
        }
    }

    public synchronized void updateQuantity(String sessionId, int productId, int quantity) {
        List<CartItem> cart = carts.get(sessionId);
        if (cart != null) {
            for (CartItem item : cart) {
                if (item.getProduct().getId() == productId) {
                    if (quantity <= 0) {
                        cart.remove(item);
                    } else {
                        item.setQuantity(quantity);
                    }
                    return;
                }
            }
        }
    }

    public List<CartItem> getCart(String sessionId) {
        return carts.getOrDefault(sessionId, new ArrayList<>());
    }

    public double getCartTotal(String sessionId) {
        return getCart(sessionId).stream()
            .mapToDouble(CartItem::getSubtotal)
            .sum();
    }

    public int getCartCount(String sessionId) {
        return getCart(sessionId).stream()
            .mapToInt(CartItem::getQuantity)
            .sum();
    }

    public synchronized void clearCart(String sessionId) {
        carts.remove(sessionId);
    }

    public String getCartJson(String sessionId) {
        List<CartItem> cart = getCart(sessionId);
        String items = cart.stream()
            .map(CartItem::toJson)
            .collect(Collectors.joining(","));
        return String.format("{\"items\":[%s],\"total\":%.2f,\"count\":%d}",
            items, getCartTotal(sessionId), getCartCount(sessionId));
    }
}
