import java.util.Scanner;

public class SavingsGoal {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        double price = sc.nextDouble();
        double weeklySave = sc.nextDouble();
        
        double totalSaved = 0;
        int weeks = 0;
        
        while (totalSaved < price) {
            weeks++;
            totalSaved += weeklySave;
            System.out.printf("Week %d: P%.2f%n", weeks, totalSaved);
        }
        
        System.out.printf("Item: %s%nWeeks Needed: %d%nExtra Money: P%.2f", name, weeks, totalSaved - price);
    }
}