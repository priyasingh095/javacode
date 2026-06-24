package Module1;//WAP to create an array of size 4 which belongs to int type and copy its values into a new array

import java.util.Arrays;
import java.util.Scanner;

public class Array_Copied_concept 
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
		 
		 
		 int rollno1[]=new int[rollno.length];
		 
		 for(int j = 0;j<rollno1.length;j++)
		 {
		 
		 rollno1[j]=rollno[j];
		 
		 }
		 
		 System.out.println("copied array of one array to another array"+Arrays.toString(rollno1));
		 





	}

}
