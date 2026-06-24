package Module1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Handling_Exception2
{

	public static void main(String[] args)
	
	{

		try
		{
		Scanner s1 = new Scanner (System.in);
		System.out.println("enter the array size");
		int array1[]=new int[s1.nextInt()];
		}
		 catch(InputMismatchException d1)
		{
			 System.out.println("handled exception, for next int method which supposed to be accept only int value");
			 Scanner s1 = new Scanner (System.in);
				System.out.println("please enter the array size as only int value->: ");
				int array1[]=new int[s1.nextInt()];
		}
		
		 catch(NegativeArraySizeException d2)

		
		{
			 System.out.println("handled exception, for next int method which supposed to be accept only int value");
			 Scanner s1 = new Scanner (System.in);
				System.out.println("please enter the array size as only positive int value->: ");
				int array1[]=new int[s1.nextInt()];
		}


	}

}
