import java.util.Scanner;

public class Jadulang {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        
        final double REFILL_PRICE = 25.00;
        final double LITERS_PER_CONTAINER = 18.9;
        final int CONTAINERS_PER_TRIP = 6;
        
        int containers = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double cash = sc.nextDouble();
        
        int water = (int) (containers * LITERS_PER_CONTAINER);
        int trips = containers / CONTAINERS_PER_TRIP;
        int extraContainers = containers % CONTAINERS_PER_TRIP;
        double total = containers * REFILL_PRICE;
        double change = cash - total;
        boolean exactPayment = cash == total;
        
        System.out.printf("Customer: %s%n", name);
        System.out.printf("Containers: %d%n", containers);
        System.out.printf("Water Delivered: %d liters%n", water);
        System.out.printf("Full Trips: %d%n", trips);
        System.out.printf("Extra Containers: %d%n", extraContainers);
        System.out.printf("Total Cost: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", cash);
        System.out.printf("Change: P%.2f%n", change);
        System.out.printf("Exact Payment: %b%n", exactPayment);
    }
}