package string;

import java.util.*;

public class convertString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String str = sc.nextLine();

        String[] words = str.split(" ");

        for (int i = 0; i < words.length; i++) {

            if (words[i].equals(words[i].toUpperCase())) {
                System.out.print(words[i]);
            }
            else {
                String first = words[i].substring(0, 1).toUpperCase();
                String rem = words[i].substring(1).toLowerCase();

                System.out.print(first + rem);
            }

            if (i < words.length - 1) {
                System.out.print(" ");
            }
        }

        sc.close();
    }
}