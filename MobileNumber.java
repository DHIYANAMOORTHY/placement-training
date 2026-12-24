package string;

import java.util.regex.*;
import java.util.*;

public class MobileNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String mobile = sc.nextLine();

        Pattern p = Pattern.compile("[0-9]{10}");
        Matcher m = p.matcher(mobile);

        if (m.matches()) {
            System.out.println("Valid Mobile Number");
        }
        else {
            System.out.println("Invalid Mobile Number");
        }
    }
}