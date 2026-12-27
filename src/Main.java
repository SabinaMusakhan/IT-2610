public class Main {
    public static void main(String[] args) {

        PhoneShop shop = new PhoneShop(3);

        Smartphone phone1 = new Smartphone("Apple", "iPhone 15", 350000, 128);
        Smartphone phone2 = new Smartphone("Samsung", "Galaxy S24", 300000, 256);
        Smartphone phone3 = new Smartphone("Xiaomi", "Redmi Note 13", 120000);

        shop.add(phone1);
        shop.add(phone2);
        shop.add(phone3);

        System.out.println("All smartphones:");
        shop.printAll();

        Smartphone phone4 = new Smartphone("Google", "Pixel 8", 280000);
        System.out.println("Add to full shop: " + shop.add(phone4));

        System.out.println("Average price: " + shop.averagePrice());
        System.out.println("Available phones: " + shop.countAvailable());

        System.out.println("Find ID 2: " + shop.findById(2));

        System.out.println("Sell phone2: " + phone2.sell());
        System.out.println("Available phones after sale: " + shop.countAvailable());
        phone2.restock();
        System.out.println("phone2 after restock: " + phone2.isAvailable());

        phone1.applyDiscount(10);
        System.out.println("phone1 after 10% discount: " + phone1.getPrice());

        phone3.setStorage(256);
        System.out.println("phone3 brand, model, storage: "
                + phone3.getBrand() + ", " + phone3.getModel() + ", " + phone3.getStorage());

        System.out.println("Remove ID 1: " + shop.removeById(1));
        System.out.println("Shop after removing:");
        shop.printAll();

        try {
            new Smartphone("Apple", "iPhone 16", -10000, 256);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
