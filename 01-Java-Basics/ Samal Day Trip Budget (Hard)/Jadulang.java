import java.util.Scanner;

public class Jadulang {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        
        final double BOAT = 30.00;
        final double ENTRANCE = 150.00;
        final double COTTAGE = 1500.00;
        
        String leader = input.nextLine();
        int people = input.nextInt();
        int travelTime = input.nextInt();
        int budget = input.nextInt();
        
        double totalBoat = (((double)people * BOAT) * 2);
        double totalEntrance = ((double)people * ENTRANCE);
        double totalAmount = totalBoat + totalEntrance + COTTAGE;
        double perPerson = totalAmount / people;
        
        int travelTimeH = travelTime / 60;
        int travelTimeM = travelTime % 60;
        
        boolean withinBudget = budget >= perPerson;
        
        System.out.println("Day Trip to Island Garden City of Samal");
        System.out.printf("Leader: %s%nGroup Size: %d%n", leader, people);
        System.out.printf("%-14s%12s%n","Item", "Amount (P)");
        System.out.printf("Boat Fare %12.2f%nEntrance Fee %12.2f%nCottage %12.2f%nTotal %12.2f%nPer Person %12.2f%nTravel Time: %d hr %d min%nWithin Budget: %b%n", totalBoat, totalEntrance, COTTAGE, totalAmount, perPerson, travelTimeH, travelTimeM, withinBudget);
    }
}
