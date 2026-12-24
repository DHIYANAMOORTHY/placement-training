package string;

public class Email {
	public static void main(String[] args)
	{
		String t = "dhiyanamoorthy@gmail.com";
		boolean b = t.matches("^[6-8]\\d{9}$");
		
		boolean Email = t.matches("^[a-zA-Z0-9.+]+@[a-z]+.[a-z]{2,}$");
		System.out.println(Email);
	}

}
