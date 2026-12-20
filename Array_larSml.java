package array;
import java.util.*;
public class Array_larSml {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];
		
		for(int i=0; i<5;i++)
		{
			arr[i] = sc.nextInt();
		}
		
		int large = arr[0];
		int small = arr[0];
		for(int i=1; i<5;i++)   
		{
			if(arr[i] > large)
			{
				large = arr[i];
			}
			
			if(arr[i]< small)
			{
				small = arr[i];
			}
		}
	System.out.println("Largest: " + large);
	System.out.println("smallest: " + small);
	
	
	
		
		
	}

}
