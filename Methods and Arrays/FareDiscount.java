import java.util.Scanner;

public class FareDiscount {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        
        char type = sc.next().charAt(0);
        
        double fare = 13.00;
        
        if (type == 'S') {
            System.out.println("Passenger: Student");
            fare *= 0.8;
        } else if (type == 'C') {
            System.out.println("Passenger: Senior Citizen");
            fare *= 0.8;
        } else if (type == 'P') {
            System.out.println("Passenger: PWD");
            fare *= 0.8;
        } else {
            System.out.println("Passenger: Regular");
        }
        
        System.out.printf("Fare: P%.2f%n", fare);
    }
}
