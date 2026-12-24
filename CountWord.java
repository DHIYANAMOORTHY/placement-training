package string;

import java.util.*;

public class CountWord{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        String[] words = str.trim().split(" ");

        System.out.println("Word Count: " + words.length);
    }
}