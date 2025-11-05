package Task9;

public class Ipad extends Product{

    private String brand;

    public Ipad(String name, double price, String brand) {
        super(name, price);
        this.brand = brand;
    }

    public void displayDetails() {
        System.out.println("Phone Name: " + Name);
        System.out.println("Price: $" + Price);
        System.out.println("Brand: " + brand);
    }
}
