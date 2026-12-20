package java_placement;
import java.util.Scanner;

public class Transf {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int m = sc.nextInt();
        int[][] a = new int[n][m];

      
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        int sum =0;
        int product =1;
       
        
        
        System.out.println("SUM & PRODUCT");
        for(int j = 0; j < m; j++) {
            for(int i = 0; i < n; i++) {
            	sum = sum + a[i][j];
            	product = product * a[i][j];
            }
           
           
        }
        System.out.println(sum);
        System.out.println(product);
    }
}
