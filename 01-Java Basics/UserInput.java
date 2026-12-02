/*In this subject, your grade is 20% Written Work, 50% Performance Task, and 30% Exam. Write a program that reads your name, your Written Work average, and your Performance Task average. Compute your grade before the exam, the exam score you need to reach a final grade of 75, and your highest possible grade if you get 100 on the exam. Use final constants for the weights and the passing grade, and printf with 2 decimal places for the numbers.

Tips: Declare the Written Work, Performance Task, Exam, and Passing Rate as constants.

Hints

Grade Before Exam: multiply each average by its weight (WW × 0.20, PT × 0.50), then add them.
Exam Score Needed: find how many points you still lack to reach a grade of 75, then divide by the exam weight (0.30). Exam total score is 100.
Highest Possible Grade: add what a perfect exam (100 × 0.30) gives you to your Grade Before Exam.
Input:
Juan Dela Cruz
80
85

Output:
Name: Juan Dela Cruz
Written Work: 80.00
Performance Task: 85.00
Grade Before Exam: 58.50
Exam Score Needed: 55.00
Highest Possible Grade: 88.50*/

import java.util.Scanner;

public class UserInput {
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
