package string;

import java.util.regex.*;
import java.util.*;

public class SpecialCharacters {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        Pattern p = Pattern.compile("[^a-zA-Z0-9\\s]");
        Matcher m = p.matcher(str);

        int count = 0;

        while (m.find()) {
            count++;
        }

        System.out.println("Special Characters: " + count);
    }
}