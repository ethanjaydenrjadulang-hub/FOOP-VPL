import java.util.Scanner;

public class IfPassorFail {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        
        String name = sc.nextLine();
        int grade = sc.nextInt();
        
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
        
        if (grade >= 75) {
            System.out.println("Remarks: Passed");
        } else {
            System.out.println("Remarks: Failed");
        }
    }
}
