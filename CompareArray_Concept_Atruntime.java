package Module1;

import java.util.Arrays;
import java.util.Scanner;

public class CompareArray_Concept_Atruntime 
{

	public static void main(String[] args) 
	
	{

		 Scanner s1 = new Scanner(System.in);
		 
		 System.out.println("enter the size array");

		 // creating the 2 arrays
		 int name[]=new int[s1.nextInt()];
		 int same[]=new int[s1.nextInt()];
		 

		 for(int i = 0 ; i<name.length;i++)
			 
		 {
			 
			 System.out.println("enter the array indexing->"+ i);
			 
			 name[i]= s1.nextInt();
			 
		 }

		 
		 for(int i = 0 ; i<name.length;i++)
			 
		 {
			 System.out.println("enter the array indexing->"+ i);
			 same[i]= s1.nextInt();
			 
		 }
		 
		 System.out.println("enter the firt array of indexing->"+ Arrays.toString(name));


		 System.out.println("enter the firt array of indexing->"+ Arrays.toString(same));
		 
		 boolean answer = Arrays.equals(name, same);
		 
		 if (answer==true)
		 {
			 System.out.println("Both arrays are equal");
		 }
		 
		 else
		 {
			 System.out.println("Both arrays are not equal");
		 }
	}

}
