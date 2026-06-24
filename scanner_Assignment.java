package practice.java;

import java.util.Scanner;

public class scanner_Assignment {

	public static void main(String[] args) 
	
	{
        Scanner s1 = new Scanner(System.in);
        
        System.out.println("please enter the value of a");
        
        byte a = s1.nextByte();
        
        System.out.println("please enter the value of b");
        
        byte b = s1.nextByte();
        
        int sum = (a+b);
        
        System.out.println("addition of 2 numbers");

        
        System.out.println(sum);

        
        s1.close();
        



	}

}
