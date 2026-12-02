import java.util.Scanner;

public class WeeklyAllowance {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        
        String name = sc.nextLine();
        double weeklyAllowance = sc.nextDouble();
        
        double dailyAllowance = weeklyAllowance / 5;
        System.out.printf("Name: %s%nWeekly Allowance: P%.2f%nDaily Allowance: P%.2f%n", name, weeklyAllowance, dailyAllowance);
    }
}
