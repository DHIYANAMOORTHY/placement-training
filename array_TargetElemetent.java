package java_placement;
import java.util.*;
public class array_TargetElemetent {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];
		
		System.out.println("Enter the array value: ");
		for(int i=0; i<5;i++)
		{
			arr[i] = sc.nextInt();
		}
		
		
		System.out.println("Enter the target value: ");
		int target = sc.nextInt();
	    boolean found = false;
	    
	    
		for(int i=0; i<5;i++)   
		{
		   if(arr[i]==target) {
			   System.out.println("Element in " + i + " index and value is : "+ (i+1));
			   found = true;
		   }
		}
		
		
		if(found == false)
			System.out.println("Element not found");
		 }

}
