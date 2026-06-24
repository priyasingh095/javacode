package Module1;

import java.util.Arrays;
import java.util.Scanner;

public class Arrays_function_at_runtime 
{

	public static void main(String[] args) 
	{
		
		Scanner s1 = new Scanner(System.in);
		System.out.println("decide what size of array wants?");

		
		int rollno[]= new int[s1.nextInt()];

		

		 for(int i = 0;i<rollno.length;i++)
		 {
			 System.out.println("Enter the value of array at index->" + i);

		
		 rollno[i]= s1.nextInt();
		 
		 }
		 
		 System.out.println(Arrays.toString(rollno));
		 
		 





	}

}
