import java.util.HashMap;

class Product {
    private int productId;
    private String name;
    private double price;

    public Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
}

class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getItemTotal() {
        return product.getPrice() * quantity;
    }
}

class ShoppingCart {
    private HashMap<Integer, CartItem> items = new HashMap<>();

    public void addProduct(Product product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }
        int id = product.getProductId();
        if (items.containsKey(id)) {
            CartItem existing = items.get(id);
            existing.setQuantity(existing.getQuantity() + quantity);
        } else {
            items.put(id, new CartItem(product, quantity));
        }
    }

    public void updateQuantity(int productId, int newQuantity) {
        if (!items.containsKey(productId)) return;
        if (newQuantity <= 0) {
            removeProduct(productId);
        } else {
            items.get(productId).setQuantity(newQuantity);
        }
    }

    public void removeProduct(int productId) {
        items.remove(productId);
    }

    public double calculateSubtotal() {
        double subtotal = 0;
        for (CartItem item : items.values()) {
            subtotal += item.getItemTotal();
        }
        return subtotal;
    }

    public void displayCart() {
        System.out.printf("%-15s %-10s %10s%n", "Product", "Quantity", "Amount");
        for (CartItem item : items.values()) {
            System.out.printf("%-15s %-10d %10.2f%n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getItemTotal());
        }

        double subtotal = calculateSubtotal();
        double discountRate = 0.0;
        if (subtotal >= 5000) discountRate = 0.10;
        else if (subtotal >= 1000) discountRate = 0.05;

        double discount = subtotal * discountRate;
        double finalAmount = subtotal - discount;

        System.out.printf("Subtotal:%28.2f%n", subtotal);
        System.out.printf("Discount (%.0f%%):%22.2f%n", discountRate * 100, discount);
        System.out.printf("Final Amount:%24.2f%n", finalAmount);
    }
}

public class ECommerceApp {
    public static void main(String[] args) {
        Product keyboard = new Product(1, "Keyboard", 800.00);
        Product mouse = new Product(2, "Mouse", 700.00);

        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(keyboard, 2);
        cart.addProduct(mouse, 1);

        cart.displayCart();
    }
}