package string;
import java.util.regex.*;

public class regex {
	public static void main(String[] args)
	{
		Pattern p = Pattern.compile("[0-9]+");
		Pattern p1 = Pattern.compile("[a-zA-Z]+");
		Pattern p3 = Pattern.compile("[a-zA-Z0-9]+");
		
		
		Matcher m =p3.matcher("Hello123java445");
		while(m.find())
		{
			System.out.println(m.group());
		}
		
	}


}
