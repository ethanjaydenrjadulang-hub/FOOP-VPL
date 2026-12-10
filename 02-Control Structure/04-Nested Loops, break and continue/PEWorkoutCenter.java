import java.util.Scanner;

public class PEWorkoutCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String exerciseName = sc.nextLine();
        int sets = sc.nextInt();
        int reps = sc.nextInt();

        System.out.println("Exercise: " + exerciseName);

        for (int set = 1; set <= sets; set++) {
            System.out.print("Set " + set + ":");
            for (int rep = 1; rep <= reps; rep++) {
                System.out.print(" " + rep);
            }
            System.out.println();
        }

        System.out.println("Total Reps: " + (sets * reps));
    }
}