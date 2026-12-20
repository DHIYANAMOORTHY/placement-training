package java_placement;
import java.util.*;
public class SumOfDigits {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();  
		int sum =0;
		
		while(n>0)
		{
			int l = n%10;
			sum = sum+l;
			n = n/10;
		}
		
		System.out.println(sum);
	}

}
