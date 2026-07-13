public class Main {
    public static void main(String[] args) {
        Computer computer = new Computer();

        System.out.println("[Using basePrice only]");
        System.out.println("Final Price = " + computer.calculatePrice(1000));
        System.out.println("\n[Using basePrice + tax]");
        System.out.println("Final Price = " + computer.calculatePrice(1000, 100));
        System.out.println("\n[Using basePrice + tax + discount]");
        System.out.println("Final Price = " + computer.calculatePrice(1000, 100, 50));
    }
}
