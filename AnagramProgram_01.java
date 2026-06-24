package Module1;

import java.util.Arrays;

public class AnagramProgram_01 
{
	
	public static void main(String[] args) 
	{
		String input = "bat";
		String output = "sab";
	char[] c1 = input.toCharArray();
	char[] c2 = output.toCharArray();
	
//	System.out.println(Arrays.toString(c1));
//	System.out.println(Arrays.toString(c2));
//	
	
	System.out.println(c1);
	System.out.println(c2);
	
//	Arrays.sort(c1);
//	Arrays.sort(c2);
	boolean b1 = Arrays.equals(c1, c2);
	
	if(b1==true)
	{
		System.out.println("Given string is Anagram");
	}
	
	else
	{
		System.out.println("Given string is not Anagram");

	}



		
	
		
	}

}
