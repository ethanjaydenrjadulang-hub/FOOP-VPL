import java.util.Scanner;

public class CanteenChange {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        
        double price = sc.nextDouble();
        int quantity = sc.nextInt();
        double cash = sc.nextDouble();
        
        double total = price * quantity;
        double change = cash - total;
        
        System.out.printf("Total: P%.2f%nCash: P%.2f%nChange: P%.2f%n", total, cash, change);
        
    }
}
