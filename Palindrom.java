package java_placement;
import java.util.*;
public class Palindrom {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int original = n;
		
	    int palindrom = 0;
	    		
	    while(n>0) {
	    	int last = n%10;
	    	palindrom = (palindrom *10) +last;
	    	n = n/10;
	    	
	    	
	    
	    }
	    if(original == palindrom)
	    {
	    	System.out.println("Palindrom number");
	    }
	    else {
	    	System.out.println("Not a palindrom number");
	    }
	}

}
