package LW_01;

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your first name : ");
        String fname = scanner.next();

        System.out.print("Enter your middle name : ");
        String mname = scanner.next();

        System.out.print("Enter your last name : ");
        String lname = scanner.next();

        System.out.println(lname+", "+fname+" "+mname.charAt(0));
    }
}
