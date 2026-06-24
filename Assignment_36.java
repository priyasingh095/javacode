package Module1;

import java.util.Arrays;

public class Assignment_36 
{

	public static void main(String[] args) 
	{

		
		int array1[]=new int[5];
		array1[0]= 34;
		array1[1]= 94;
		array1[2]= 33;
		array1[3]= 35;
		array1[4]= 84;
		
		int checknopresent= 34;
		
		System.out.println(Arrays.toString(array1));
		
		for(int i = 0;i<array1.length;i++)
			
		{
			
			if (array1[i]==checknopresent)
			{
				System.out.println("check 34 is present->" + checknopresent );
			}
			
		}
		

	}

}
