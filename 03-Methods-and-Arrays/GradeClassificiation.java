import java.util.Scanner;
public class Jadulang {
    public static void main(String[]args) {
        Scanner sc =  new Scanner(System.in);
        
        int passCount = 0;
        int failCount = 0;
        
        System.out.print("How many grades will you input? ");
        int count = sc.nextInt();
        int number[] = new int [count];
        sc.nextLine();
        for (int i = 0; i < count; i++) {
            System.out.println("Enter grade " + (i + 1) + ": ");
            number[i] = sc.nextInt();
            if (number[i] >= 75) {
                passCount++;
            } else {
                failCount++;
            }
        }
        
        System.out.printf("Results: %nPass: %d%nFail: %d%n", passCount, failCount);
    }
}