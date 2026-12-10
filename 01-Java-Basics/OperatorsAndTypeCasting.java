/*Create a Java program that stores 4000 seconds and three quiz scores (85, 90, and 78). Print the seconds as hours, minutes, and seconds using / and %, print the average of the three scores with decimals (use a cast), and print true if the number of seconds is even.

Input:
(None)

Output:
4000 seconds = 1 hr 6 min 40 sec
Average of 85, 90, 78 = 84.33333333333333
Is 4000 even? true*/

class OperatorsAndTypeCasting {
    public static void main(String [] args) {
        int totalSeconds = 4000;
        int seconds = totalSeconds % 60;
        int totalMinutes = totalSeconds / 60;
        int minutes = totalMinutes % 60;
        int hours  = totalMinutes / 60;
        System.out.println("4000 seconds = " + hours + " hr " + minutes + " min " + seconds + " sec");
        
        double average = (double)(85 + 90 + 78) / 3;
        System.out.println("Average of 85, 90, 78 = " + average);
        
        System.out.println("Is 4000 even? " + (totalSeconds % 2 == 0));
    }
}
