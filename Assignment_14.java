package practice.java;

import java.util.Scanner;

public class Assignment_14 //Wap Using if-else conditional Statement Such that above 18 You can Vote  and Below 18 You canot vote using Scanner Class
{

	public static void main(String[] args) 
	
	{
		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter your age");
        int age = s1.nextInt();
      
      if(age > 18)// true
      {
    	  System.out.println("Person can vote");
      }
      
      else
      {
    	  System.out.println("Person cannot vote");
      }
	}

}
