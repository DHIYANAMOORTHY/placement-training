package string;
import java.util.*;
public class StringCount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String name = sc.nextLine();
		
		for(int i=0;i<name.length();i++)
		{
			char ch = name.charAt(i);
			
			for(int j=name.length() ;j>i;j--)
			{
				System.out.println(ch);
			}
		}

	}

}
