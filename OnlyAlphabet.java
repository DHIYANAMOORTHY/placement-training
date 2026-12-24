package string;

import java.util.regex.*;
import java.util.*;

public class OnlyAlphabet {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        Pattern p = Pattern.compile("[a-zA-Z]+");
        Matcher m = p.matcher(str);

        if (m.matches()) {
            System.out.println("Only Alphabets");
        }
        else {
            System.out.println("Not Only Alphabets");
        }
    }
}