public class Main {
    public static void main(String[] args) {

        PhoneShop shop = new PhoneShop(3);

        Smartphone phone1 = new Smartphone(
                "Apple", "iPhone 15", 350000, 128
        );

        Smartphone phone2 = new Smartphone(
                "Samsung", "Galaxy S24", 300000, 256
        );

        Smartphone phone3 = new Smartphone(
                "Xiaomi", "Redmi Note 13", 120000
        );

        shop.add(phone1);
        shop.add(phone2);
        shop.add(phone3);

        System.out.println("All smartphones:");
        shop.printAll();

        System.out.println("Average price:");
        System.out.println(shop.averagePrice());

        System.out.println("Available phones:");
        System.out.println(shop.countAvailable());

        phone1.applyDiscount(10);

        System.out.println("After discount:");
        System.out.println(phone1);

        try {
            Smartphone phone4 = new Smartphone(
                    "Apple", "iPhone 16", -10000, 256
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: "
                    + e.getMessage());
        }
    }
}