import java.util.Scanner;
public class Jadulang {
    public static void main (String[]args) {
        Scanner sc = new Scanner (System.in);
        
        int[] number = new int[5];
        
        for (int i = 0; i < 5; i++) {
            number[i] = sc.nextInt();
        }
        System.out.println("Your favorite numbers are:");
        
        for (int i = 0; i < 5; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            System.out.println(number[i]);
        }
    }
}