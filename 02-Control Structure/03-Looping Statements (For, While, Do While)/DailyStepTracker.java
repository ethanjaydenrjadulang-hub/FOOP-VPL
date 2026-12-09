import java.util.Scanner;
public class DailyStepTracker {
    public static void main(String[]args) {
        Scanner sc = new Scanner (System.in);
        
        final int GOAL = 10000;
        
        int days = sc.nextInt();
        int total = 0;
        int goalDays = 0;
        for (int day = 1; day <= days; day++) {
            int steps = sc.nextInt();
            System.out.println("Day " + day + ": " + steps + " steps");
            total += steps;
            if (steps >= GOAL) {
                goalDays++;
            }
        }
        double average = (double) total / days;
        System.out.printf("Total Steps: %d%nAverage Steps: %.2f%nDays Goal Reached: %d%n", total, average, goalDays);
    }
}