/*The school clinic records each student's Body Mass Index (BMI) during the annual health check. Write a program that reads a student's name, weight in kilograms, and height in centimeters. Convert the height to meters, then compute the BMI using this formula: BMI = weight / (height in meters x height in meters). Under the WHO adult guide, a BMI from 18.5 up to but not including 25.0 is in the normal range. Store 18.5 and 25.0 as final constants, and print true or false for the normal range using relational and logical operators. Use printf with 2 decimal places for the weight, height, and BMI.

TIP: use this line for BMI boolean normal = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;

Input:
Isagani
58.5
168

Output:
Name: Isagani
Weight: 58.50 kg
Height: 1.68 m
BMI: 20.73
Normal BMI: true*/

import java.util.Scanner;

public class BMICheck {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        final double NORMAL = 18.;
        final double OVERWEIGHT = 25.0;
        
        String name = input.nextLine();
        double weight = input.nextDouble();
        double heightCentimeters = input.nextDouble();
        
        double heightMeters = heightCentimeters / 100;
        double bmi = weight / (heightMeters * heightMeters);
        boolean normal = bmi >= NORMAL && bmi < OVERWEIGHT;
        
        System.out.printf("Name: %s%nWeight: %.2f kg%nHeight: %.2f m%nBMI: %.2f%nNormal BMI: %b%n", name, weight, heightMeters, bmi, normal);
        
        
    }
}
