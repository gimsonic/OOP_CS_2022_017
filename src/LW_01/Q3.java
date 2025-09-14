package LW_01;

import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter length in Centimeters : ");

        float cm = scanner.nextFloat();
        double total_inches = (float)cm / 2.54;

        int feet = (int)(total_inches/12);
        double inches = total_inches % 12;

        System.out.println("Feets  : "+feet);
        System.out.printf("Inches : %.2f",inches);
    }
}
