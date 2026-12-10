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
