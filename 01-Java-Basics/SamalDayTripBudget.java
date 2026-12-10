/*A barkada is planning a day trip to the Island Garden City of Samal. In this activity, use these sample prices: the boat fare is P30.00 per person each way (they ride going there and coming back), the beach entrance fee is P150.00 per person, and one cottage for the whole group costs P1500.00. Write a program that reads the group leader's name, the number of people, the total travel time in minutes, and the budget per person. Compute the cost of each item, the total, and the cost per person. Convert the travel time to hours and minutes using / and %. Show whether the cost per person is within the budget (equal to the budget still counts). The first line must show the double quotes, so use \" inside the String. Print the cost table with printf: the item name is left-aligned in 14 spaces, and the amount is right-aligned in 12 spaces with 2 decimal places.

Tips: for spaces use  %-14s%12s%n and %-14s%12.2f%n in your printf

%-14s - Prints a String in a space 14 characters wide. The - puts the text on the left, and spaces fill the rest of the 14.

%12s or %12.2f - Prints a decimal number (f) in a space 12 characters wide with 2 decimal places (.2). There’s no -, so the number sits on the right, with spaces added in front.

Sample for printing Item and Amount (P) System.out.printf("%-14s%12s%n", "Item", "Amount (P)");

Input:
Padre Florentino
12
95
400

Output:
Day Trip to "Island Garden City of Samal"
Leader: Padre Florentino
Group Size: 12
Item            Amount (P)
Boat Fare           720.00
Entrance Fee       1800.00
Cottage            1500.00
Total              4020.00
Per Person          335.00
Travel Time: 1 hr 35 min
Within Budget: true*/

import java.util.Scanner;

public class SamalDayTripBudget {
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
