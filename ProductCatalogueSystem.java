import java.util.HashMap;

class Product {
    private int productId;
    private String name;
    private double price;
    private int quantity;

    public Product(int productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getProductId() { return productId; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Price: %.2f | Qty: %d", productId, name, price, quantity);
    }
}

public class ProductCatalogueSystem {
    private HashMap<Integer, Product> catalogue = new HashMap<>();

    public void addProduct(Product p) {
        if (catalogue.containsKey(p.getProductId())) {
            System.out.println("Product ID already exists: " + p.getProductId());
            return;
        }
        catalogue.put(p.getProductId(), p);
    }

    public Product searchProduct(int id) {
        return catalogue.get(id);
    }

    public void updatePrice(int id, double newPrice) {
        Product p = catalogue.get(id);
        if (p != null) p.setPrice(newPrice);
    }

    public void removeProduct(int id) {
        catalogue.remove(id);
    }

    public void displayAll() {
        for (Product p : catalogue.values()) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {
        ProductCatalogueSystem store = new ProductCatalogueSystem();
        store.addProduct(new Product(1, "Laptop", 55000, 10));
        store.addProduct(new Product(2, "Headphones", 2000, 25));
        store.updatePrice(2, 1800);
        store.displayAll();
    }
}
