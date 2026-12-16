package java_placement;
import java.util.*;

public class Simple_interest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("P : " );
		double principle = sc.nextDouble();
		System.out.print("R : " );
		double rate = sc.nextDouble();
		System.out.print("Y : " );
		int year = sc.nextInt();
		
		double SI = (principle * rate * year)/100;
		
		System.out.println("simple interest is : " + SI);
		

	}

}
