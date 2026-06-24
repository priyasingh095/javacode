package Module1;

import java.util.Scanner;

public class Switch_case_program 
{

	public static void main(String[] args) 
	
	{
		
		Scanner s1 = new Scanner(System.in);
		System.out.println("lunch chrome browser");
		System.out.println("lunch egde browser");
		System.out.println("lunch internet explorer browser");
		System.out.println("lunch firefox browser");
		System.out.println("enter the browser name");

		
         int input = s1.nextInt();
		
		switch(input)
		{
		case 1 :
	    
			
			System.out.println("chrome");
			 
			break;

		case 2 :

			System.out.println("edge");

			break;
			
		case 3 :

			
			System.out.println("internet explorer");

			break;
			
			
		case 4 :
			
			System.out.println("firefox");

			break;
			
			
	    default :
	    	
	    	
			System.out.println("sorry wrong selection");

			
		}


	}

}
