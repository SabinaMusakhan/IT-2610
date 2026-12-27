public class SmartphoneTest {
    public static void main(String[] args) {

        // normal cases
        Smartphone p = new Smartphone("Apple", "iPhone 15", 350000, 128);
        check("price is saved", p.getPrice() == 350000);
        check("new phone is available", p.isAvailable());

        p.applyDiscount(10);
        check("10% discount works", p.getPrice() == 315000);

        PhoneShop shop = new PhoneShop(1);
        shop.add(p);
        check("findById finds the phone", shop.findById(p.getId()) == p);

        // boundary cases
        check("storage 1 is accepted", new Smartphone("A", "B", 100, 1).getStorage() == 1);
        check("full shop does not accept phone", !shop.add(new Smartphone("A", "B", 100)));
        check("empty shop average is 0", new PhoneShop(5).averagePrice() == 0);

        // invalid cases
        try {
            new Smartphone("Apple", "iPhone", 0, 128);
            check("price 0 is rejected", false);
        } catch (IllegalArgumentException e) {
            check("price 0 is rejected", true);
        }

        try {
            new Smartphone("", "iPhone", 1000);
            check("empty brand is rejected", false);
        } catch (IllegalArgumentException e) {
            check("empty brand is rejected", true);
        }

        try {
            new PhoneShop(0);
            check("capacity 0 is rejected", false);
        } catch (IllegalArgumentException e) {
            check("capacity 0 is rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}
