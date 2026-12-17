package java_placement;

public class Break_Continue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Continue until 7 : ");
      for(int i=1;i<=10;i++)
      {
    	  if(i==7)
    	  {
    		  break;
    	  }
    	  System.out.println(i);
      }
     
      System.out.println( "odd number skip  : ");
      for(int i=1;i<=10;i++)
      {
    	  if(i%2!=0)
    	  {
    		  continue;
    	  }
    	  System.out.println(i);
      }
      
      
      
 

}}
