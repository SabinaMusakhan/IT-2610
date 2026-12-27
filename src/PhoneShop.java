public class PhoneShop {
    private Smartphone[] phones;
    private int size;

    public PhoneShop(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        phones = new Smartphone[capacity];
        size = 0;
    }

    public boolean add(Smartphone phone) {
        if (phone == null) {
            throw new IllegalArgumentException("Phone cannot be null");
        }
        if (size == phones.length) {
            return false; // array is full
        }
        phones[size] = phone;
        size++;
        return true;
    }

    public Smartphone findById(int id) {
        for (int i = 0; i < size; i++) {
            if (phones[i].getId() == id) {
                return phones[i];
            }
        }
        return null; // not found
    }

    public boolean removeById(int id) {
        for (int i = 0; i < size; i++) {
            if (phones[i].getId() == id) {
                // move the next phones one step to the left
                for (int j = i; j < size - 1; j++) {
                    phones[j] = phones[j + 1];
                }
                size--;
                phones[size] = null;
                return true;
            }
        }
        return false; // not found
    }

    public double averagePrice() {
        if (size == 0) {
            return 0; // array is empty
        }
        double sum = 0;
        for (int i = 0; i < size; i++) {
            sum += phones[i].getPrice();
        }
        return sum / size;
    }

    public int countAvailable() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (phones[i].isAvailable()) {
                count++;
            }
        }
        return count;
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("Shop is empty");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println(phones[i]);
        }
    }
}
