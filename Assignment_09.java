package practice.java;

import java.util.Scanner;

public class Assignment_09 

{
	
	public static void main(String[] args) 
	
	{

		Scanner s1 = new Scanner(System.in);
		System.out.println("enter your name");
		String name = s1.next();
		System.out.println("enter your value of a");
		int a= s1.nextInt();
		System.out.println("enter your value of b");
        byte b = s1.nextByte();
		System.out.println("enter your value of c");
        short c = s1.nextShort();
		System.out.println("enter your value of l");

        long l = s1.nextLong();
		System.out.println("enter your value of d");

        double d = s1.nextDouble();
		System.out.println("enter your value of f");

		float f = s1.nextFloat();
		System.out.println("enter your answer");

		boolean answer = s1.nextBoolean();

		s1.close();


	}

}
