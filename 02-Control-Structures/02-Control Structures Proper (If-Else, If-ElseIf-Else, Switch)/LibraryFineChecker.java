import java.util.Scanner;
public class LibraryFineChecker {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        
        String name = sc.nextLine();
        char type = sc.next().charAt(0);
        int overdue = sc.nextInt();
        
        double ratePerDay;
        if (type == 'R') {
            ratePerDay = 20.00;
        }
        else if (type == 'F') {
            ratePerDay = 10.00;
        }
        else {
            ratePerDay = 5.00;
        }
        
        double fine = (double) overdue * ratePerDay;
        String borrowing;
        if (fine >= 100.00) {
            borrowing = "Suspended";
        }
        else {
            borrowing = "Allowed";
        }
        System.out.printf("Borrower: %s%nDays Overdue: %d%nFine: P%.2f%nBorrowing: %s%n", name, overdue, fine, borrowing);
    }
}