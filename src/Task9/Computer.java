package Task9;

public class Computer extends Product {

    private int Storage;

    public Computer(String name, double price, int storage) {
        super(name, price);
        Storage = storage;
    }

    public void displayDetails() {
        System.out.println("Laptop Name: " + Name);
        System.out.println("Price: $" + Price);
        System.out.println("RAM Size: " + Storage + " GB SSD");
    }
}
