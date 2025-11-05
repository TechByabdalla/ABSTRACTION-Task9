package Task9;

public abstract class Product {

    protected String Name;
    protected double Price;

    public Product(String name, double price) {
        Name = name;
        Price = price;
    }

    public abstract void displayDetails();
    
    public double computeTotalCost(double quantity){
        return Price * quantity;
    }



}