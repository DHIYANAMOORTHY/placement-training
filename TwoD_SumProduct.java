package array;
import java.util.*;
public class TwoD_SumProduct {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		int[][] arr = new int[n][m];
		
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<m;j++)
			{
				arr[i][j] = sc.nextInt();
			
			}
		}
		
		for(int i=0;i<n;i++)
		{
			int sum =0;
			int product =1;
			for(int j=0;j<m;j++)
			{
				sum = sum + arr[i][j];
				product = product * arr[i][j];
			}
			System.out.println("Sum: " +sum);
			System.out.println("Product: " +product);
		
			
		}

	}

}
