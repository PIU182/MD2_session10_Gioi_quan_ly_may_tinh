public class Computer {
    private double basePrice;
    private double tax;
    private double discount;

    public double calculatePrice(double basePrice) {
        return basePrice;
    }

    public double calculatePrice(double basePrice, double tax) {
        return basePrice + tax;
    }

    public double calculatePrice(double basePrice, double tax, double discount) {
        return basePrice + tax - discount;
    }
}
