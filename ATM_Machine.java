package Module1;

import java.util.Scanner;

public class ATM_Machine
{

	public static void main(String[] args) 
	{
		double balance = 10000;
		Scanner sc = new Scanner(System.in);
		
		while(true)
		{
		
		System.out.println("Check Balance");
		System.out.println("Deposite");
		System.out.println("Withdraw");
		System.out.println("Exit");
		



		  System.out.print("Enter Choice: ");
          int choice = sc.nextInt();
		

		   switch(choice)
		   {
		       case 1 :
		    	   System.out.println("balance= " + balance);
		    	 break; 
		    	   
		       case 2 :
		    	   
		    	   
		    	   System.out.println("Enter the Deposite Amount");
		    	   double deposite = sc.nextDouble();
		    	   balance = balance +deposite;
		    	   System.out.println("New balance  " + balance);
		    	 break;  
		    	 
		       case 3 :
		    	   System.out.print("Enter Amount to Withdraw: ");
                   double withdraw = sc.nextDouble();

                   if (withdraw <= balance) {
                       balance = balance - withdraw;
                       System.out.println("Remaining Balance = " + balance);
                   } else {
                       System.out.println("Insufficient Balance");
                   }
		    	 
		       case 4 :
                   System.out.println("Thank You For Using ATM");
                   sc.close();
                   System.exit(0);		    	
                   break;
		    	 
		    	 default:
		    		 
		    	 
			    	   System.out.println("Invalid choice");

		    	  
		   }
		}


	}
}


