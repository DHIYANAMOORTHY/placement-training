package java_placement;

import java.util.Scanner;

public class operator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a  = sc.next().charAt(0);
		
		
		
		
		if(a>=47 && a<=57)
		{
			System.out.println("number");
		}
		else if((a >=65 && a <=90) || (a >=97 && a<=112))
		{
			System.out.println("Alphabate");
		}
		else {
			System.out.println("special");
		}
			
	}

}
