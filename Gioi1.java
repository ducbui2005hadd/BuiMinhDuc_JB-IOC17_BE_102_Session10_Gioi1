class Computer {
    public double calculatePrice(double basePrice) {
        System.out.println("[Using basePrice only]");
        return basePrice;
    }

    public double calculatePrice(double basePrice, double tax) {
        System.out.println("[Using basePrice + tax]");
        return basePrice + tax;
    }

    public double calculatePrice(double basePrice, double tax, double discount) {
        System.out.println("[Using basePrice + tax + discount]");
        return basePrice + tax - discount;
    }
}

public class Gioi1 {
    public static void main(String[] args) {
        Computer myComp = new Computer();

        double price1 = myComp.calculatePrice(1000.0);
        System.out.println("Final Price = " + price1);
        System.out.println();

        double price2 = myComp.calculatePrice(1000.0, 100.0);
        System.out.println("Final Price = " + price2);
        System.out.println();

        double price3 = myComp.calculatePrice(1000.0, 100.0, 50.0);
        System.out.println("Final Price = " + price3);
    }
}