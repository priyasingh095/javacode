package Module1;

public class ReverseString_Concept 
{

	public static void main(String[] args) 
	{

		String name = "radar";
		String Reverse = "";
		
		for(int i = name.length()-1;i>=0;i--)
		{
			char s1=  name.charAt(i);
			Reverse = Reverse+s1;
		}

		System.out.println("input is->"+name);
		System.out.println("output is->"+Reverse);
		
		if(name.equals(Reverse))
		{
			System.out.println("String is palindrome");
		}
		
		else
		{
			System.out.println("String is not palindrome");

		}

	}

}
