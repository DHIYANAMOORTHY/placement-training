package string;

import java.util.regex.*;
import java.util.*;

public class CountDigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        Pattern p = Pattern.compile("[0-9]");
        Matcher m = p.matcher(str);

        int count = 0;

        while (m.find()) {
            count++;
        }

        System.out.println("Digit Count: " + count);
    }
}