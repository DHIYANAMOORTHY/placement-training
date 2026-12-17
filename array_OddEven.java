package java_placement;
import java.util.*;
public class array_OddEven {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];
		
		for(int i=0; i<5;i++)
		{
			arr[i] = sc.nextInt();
		}
		
		
		int odd_sum =0;
		int even_sum=0;
		for(int i=0; i<5;i++)    //foreach loop  for(int i :arr)
		{
			if(arr[i] % 2==0)
			{
				even_sum = even_sum + arr[i];
			}
			else
			{
				odd_sum = odd_sum +arr[i];
			}
			
		}
	
		
		System.out.println("EVEN : " +even_sum);
		System.out.println("Odd : " + odd_sum);
		
		
	}

}
