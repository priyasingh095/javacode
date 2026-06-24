package Module1;

import java.util.Scanner;

public class Mini_Project 
{

	public static void main(String[] args) 
	{
		int myNumb= (int) (Math.random()*100);
		Scanner sc = new Scanner(System.in);
		int userNumb = 0;
		do
		{
          System.out.println("Guess my Number: ");	
          
  		     userNumb = sc.nextInt();

            if(userNumb==myNumb)
			{
				System.out.println("Whoooo..Correct Number!!!");
				break;
				
			}
            
            else if(userNumb>myNumb)
            {
				System.out.println("Number is too Large");

            }
            
            else
            	
            {
				System.out.println("Number is too small");

            }
		}
			
            while(userNumb>=0);
            
				
					System.out.println("My Number was " +  myNumb);
				sc.close();
	}
}
           
            
		
	

