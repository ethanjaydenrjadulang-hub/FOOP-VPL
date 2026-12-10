import java.util.Scanner;

public class Jadulang{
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
