package LW_01;

import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter odd length word : ");
        String word = scanner.next();

        if(word.length()%2 == 0){
            System.out.println("Please enter an odd length word");
        }else{
            int mid_word = word.length()/2;


            System.out.println("Middle character : "+ word.charAt(mid_word));
        }
    }
}
