import java.util.Scanner;

public class EWalletProgram {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        
        double balance = sc.nextDouble();
        int choice;
        
        do {
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    double cashInAmount = sc.nextDouble();
                    balance += cashInAmount;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", cashInAmount, balance);
                    break;
                case 2:
                    double payAmount = sc.nextDouble();
                    if (balance >= payAmount) {
                        balance -= payAmount;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", payAmount, balance);
                    } else {
                        System.out.println("Payment declined. Not enough balance.");
                    }
                    break;
                case 3:
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                case 4:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
        
        System.out.printf("Final Balance: P%.2f", balance);
    }
}