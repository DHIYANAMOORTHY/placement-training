package array;

import java.util.*;

public class Array_MatrixInverse {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] a = new int[2][2];

      
      

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                a[i][j] = sc.nextInt();
            }
        }

       
        int det = (a[0][0] * a[1][1]) -  (a[0][1] * a[1][0]);

        System.out.println("Determinant = " + det);

        if (det == 0) 
        {
        	
            System.out.println("Inverse does not exist");
        }
        else {

         
            double[][] inverse = new double[2][2];

            inverse[0][0] = (double) a[1][1] / det;
            inverse[0][1] = (double) -a[0][1] / det;
            inverse[1][0] = (double) -a[1][0] / det;
            inverse[1][1] = (double) a[0][0] / det;

            
            System.out.println("Inverse Matrix:");

            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    System.out.print(inverse[i][j]);
                }
                System.out.println();
            }
        }

   
    }
}