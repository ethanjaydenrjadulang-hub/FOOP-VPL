import java.util.Scanner;

public class TuronSalesTracker{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        final double PRICE_PER_TURON = 15.00;
        final int SOLD_OUT_LIMIT = 120;
        
        int numberOfDays = sc.nextInt();
        int totalPieces = 0;
        int soldOutDays = 0;
        
        for (int day = 1; day <= numberOfDays; day++) {
            int piecesSold = sc.nextInt();
            totalPieces += piecesSold;
            
            if (piecesSold >= SOLD_OUT_LIMIT) {
                soldOutDays++;
            } 
            
            System.out.println("Day " + day + ": " + piecesSold + " pieces");
        }
        
        double totalSales = totalPieces * PRICE_PER_TURON;
        double averagePerDay = (double) totalPieces / numberOfDays;
        
        System.out.printf("Total Pieces: %d%nTotal Sales: P%.2f%nAverage per Day: %.2f%nSold-Out Days: %d", totalPieces, totalSales, averagePerDay, soldOutDays);
        
    }
}