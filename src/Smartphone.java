public class Smartphone {
    private static int nextId = 1;

    private final int id;
    private String brand;
    private String model;
    private double price;
    private int storage;
    private boolean available;

    public Smartphone(String brand, String model, double price, int storage) {
        setBrand(brand);
        setModel(model);
        setPrice(price);
        setStorage(storage);

        this.id = nextId++;
        this.available = true;
    }

    public Smartphone(String brand, String model, double price) {
        this(brand, model, price, 128);
    }

    // ===== Getters =====

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    public int getStorage() {
        return storage;
    }

    public boolean isAvailable() {
        return available;
    }

    // ===== Setters (no setter for id and available) =====

    public void setBrand(String brand) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand cannot be empty");
        }
        this.brand = brand;
    }

    public void setModel(String model) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model cannot be empty");
        }
        this.model = model;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.price = price;
    }

    public void setStorage(int storage) {
        if (storage <= 0) {
            throw new IllegalArgumentException("Storage must be positive");
        }
        this.storage = storage;
    }

    // ===== Behaviour methods =====

    public boolean sell() {
        if (!available) {
            return false;
        }
        available = false;
        return true;
    }

    public void restock() {
        available = true;
    }

    public void applyDiscount(double percent) {
        if (!Double.isFinite(percent) || percent < 0 || percent >= 100) {
            throw new IllegalArgumentException("Discount must be from 0 to 99.99 percent");
        }
        setPrice(price * (1 - percent / 100));
    }

    @Override
    public String toString() {
        return "ID: " + id
                + ", Brand: " + brand
                + ", Model: " + model
                + ", Price: " + price
                + ", Storage: " + storage + " GB"
                + ", Available: " + available;
    }
}
