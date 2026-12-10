import java.util.Scanner;

public class Jadulang {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double writtenWork = input.nextDouble();
        double performanceTask = input.nextDouble();
        
        double writtenWorkWeight = writtenWork * 0.2;
        double performanceTaskWeight = performanceTask * 0.5;
        double beforeExam = writtenWorkWeight + performanceTaskWeight;
        double scoreNeeded = ((75 - beforeExam) /0.3);
        double highestPossible = ((100 * 0.30) + beforeExam);
        System.out.println("Name: " + name);
        System.out.printf("Written Work: %.2f%n", writtenWork);
        System.out.printf("Performance Task: %.2f%n", performanceTask);
        System.out.printf("Grade Before Exam: %.2f%n", beforeExam);
        System.out.printf("Exam Score Needed: %.2f%n", scoreNeeded);
        System.out.printf("Highest Possible Grade: %.2f%n", highestPossible);
    
    }
}
