/*Create a Java program that stores your profile in variables and prints it as a profile card. Use a String for your name, an int for your age, a char for your section letter, a double for your height in meters, a boolean for whether you have a pet, and a constant (final) for your school. Use your own information.

Input:
(None)

Output:
Name: Ana Reyes
Age: 16
Section: A
Height: 1.55 m
Has pet: true
School: Ateneo de Davao SHS*/

public class VariablesAndDataTypes {
    public static void main (String[]args){
        String name = "Ethan Jayden Jadulang";
        int age = 17;
        char section = 'A';
        double height = 1.50;
        boolean hasPet = true;
        String school = "Ateneo de Davao SHS";
        
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Section: " + section);
        System.out.println("Height: " + height + " m");
        System.out.println("Has pet: " + hasPet);
        System.out.println("School: " + school);
    }
}
