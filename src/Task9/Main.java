package Task9;

public class Main {
    public static void main(String[] args) {
        Computer comp1 = new Computer("HP Envy", 800.0, 512);
        Ipad ipad1 = new Ipad("Galaxy S22", 700.0, "Samsung");

        comp1.displayDetails();
        System.out.println(" ");
        ipad1.displayDetails();

        System.out.println("\nThe concrete method that computes a value ");
        System.out.println("The net cost of 10 HP Envy computers is : " +"$"+comp1.computeTotalCost(10));
        System.out.println("The net cost of 8 Galaxy S22 is : " +"$"+ ipad1.computeTotalCost(8));
    }
}
