/*Your org is selling its official shirt for P285.00 each. Shirts come from the printer packed 5 to a pack. Write a program that reads the number of shirts ordered, the buyer's full name, the shirt size (a word such as Small, Medium, or Large), and the amount the buyer has paid so far. Show only the first letter of the size. Compute the number of full packs and loose shirts, the total cost, the balance left to pay, the percent paid as a whole number (paid / total x 100, cast to int), and whether the order is fully paid. Store the price and the pack size as final constants. Note: the number of shirts is read before the name, so clear the leftover Enter with sc.nextLine() before reading the name.

Tips: Use this line for getting fully paid: boolean fullyPaid = paid >= total; 

This activity also uses nextLine() buffer.

Input:
12
Placido Penitente
Medium
2500

Output:
Buyer: Placido Penitente
Size: M
Shirts: 12
Packs of 5: 2
Loose Shirts: 2
Total Cost: P3420.00
Amount Paid: P2500.00
Balance: P920.00
Percent Paid: 73%
Fully Paid: false*/

import java.util.Scanner;

public class OrgShirtOrder{
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        final double COST = 285.00;
        
        int shirts = input.nextInt();
        input.nextLine();
        String name = input.nextLine();
        char size = input.next().charAt(0);
        double paid = input.nextDouble();
        
        int packs = shirts / 5;
        int loose = shirts % 5;
        double total = shirts * COST;
        double balance = total - paid;
        int percent = (int)((paid / total) * 100);
        boolean fullyPaid = fullyPaid = paid >= total;
        
        System.out.printf("Buyer: %s%nSize: %c%nShirts: %d%nPacks of 5: %d%nLoose Shirts: %d%nTotal Cost: P%.2f%nAmount Paid: P%.2f%nBalance: P%.2f%nPercent Paid: %d%%%nFully Paid: %b%n", name, size, shirts, packs, loose, total, paid, balance, percent, fullyPaid);
    }
}
