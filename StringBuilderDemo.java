

		package string;

		public class StringBuilderDemo {

		    public static void main(String[] args) {
		    	String s1 = "Java";
		        StringBuilder sb = new StringBuilder(s1);
		     
		        
		        sb.append(" World");
		        System.out.println(sb);

		        sb.insert(5, " Java");
		        System.out.println(sb);

		        sb.delete(5, 10);
		        System.out.println(sb);

		        sb.reverse();
		        System.out.println(sb);
		        
		        
		        
		         s1 = sb.toString();
		        System.out.println(s1);
		        System.out.println(sb);
		    }
	

}
		
		
	
		
