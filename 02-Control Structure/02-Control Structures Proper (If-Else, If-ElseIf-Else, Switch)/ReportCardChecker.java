import java.util.Scanner;

public class ReportCardChecker {
    public static void main(String[]args) {
        Scanner sc = new Scanner (System.in);
        
        String name = sc.nextLine();
        int grade1 = sc.nextInt();
        int grade2 = sc.nextInt();
        int grade3 = sc.nextInt();
        int grade4 = sc.nextInt();
        
        double average = (grade1 + grade2 + grade3 + grade4) / 4.0;
        
        String descriptor;
        if (average >=90) {
            descriptor = "Outstanding";
        } else if (average >= 85) {
            descriptor = "Very Satisfactory";
        } else if (average >=80) {
            descriptor = "Satisfactory";
        } else if (average >= 75) {
            descriptor = "Fairly Satisfactory";
        } else {
            descriptor = "Did Not Meet Expectations";
        }
        
        String remarks;
        if (average >= 75) {
            remarks = "Passed";
        } else {
            remarks = "Failed";
        }
        
        String honor;
        if (average >= 98) {
            honor = "With Highest Honors";
        } else if (average >= 95) {
            honor = "With High Honors";
        } else if (average >= 90) {
            honor = "With Honors";
        } else {
            honor = "None";
        }
        
        System.out.printf("Name: %s%nAverage: %.2f%nDescriptor: %s%nRemarks: %s%nHonor: %s%n", name, average, descriptor, remarks, honor);
        
    }
}