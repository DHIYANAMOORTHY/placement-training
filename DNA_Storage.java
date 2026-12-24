package string;

import java.util.Scanner;

public class DNA_Storage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();
            
            for(int i =0;i<n;i+=2)
            {
                String sub = s.substring(i,i+2);
                
                if(sub.equals("00"))
                {
                    System.out.print("A");
                }
                else if(sub.equals("01"))
                {
                    System.out.print("T");
                }
                else if(sub.equals("10"))
                {
                    System.out.print("C");
                }
                 else if(sub.equals("11"))
                {
                    System.out.print("G");
                }
                
                
            }
            System.out.println();
            t--;
        }
    }
}
