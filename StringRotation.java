package string;

import java.util.*;

public class StringRotation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        String temp = s1 + s1; //important line

        if (s1.length() == s2.length() && temp.contains(s2)) {
            System.out.println("Rotation");
        }
        else {
            System.out.println("Not Rotation");
        }
    }
}