package Module1;

import java.util.Arrays;

public class Anagram_Problem 
{

	public static void main(String[] args) 
	
	{

		String name1 = "priya";

		String name2 = "listen";
		
		if(name1.length()==name2.length())
		{
			System.out.println("the given string length is same  then its  a anagram ");
			
		}
		
		else
		{
			System.out.println("Let find out the Anagram");
		
			
			char c1 []= name1.toCharArray();
			char c2 []= name2.toCharArray();
			
			Arrays.sort(c1);
			Arrays.sort(c2);
			
			
			System.out.println("After sorting ->" + Arrays.toString(c1));
			System.out.println("After sorting ->" + Arrays.toString(c2));
			
			if(Arrays.equals(c1, c2)== true)
			{
				System.out.println("if both arrays is same then its anagram");
			}

			else 
			{
				System.out.println("if not same then its not anagram");

			}



		}

	}

}
