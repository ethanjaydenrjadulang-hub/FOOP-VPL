/*Mount Apo is the highest mountain in the Philippines, at 2,954 meters. Store the mountain’s name in a String and its height in an int. Convert the height to feet (1 meter = 3.28084 feet), then print all three values using printf. Use %s for the name, %d for the meters, and %.2f for the feet.

Input:
(None)

Output:
Mountain: Mount Apo
Height: 2954 meters
Height in feet: 9691.60*/

public class Format {
    public static void main(String[] args){
        String name = "Mount Apo";
        int height = 2954;
        double heightFeet = height * 3.28084;
        
        System.out.printf("Mountain: %s%nHeight: %d meters %nHeight in feet: %.2f%n", name, height, heightFeet);
    }
}
