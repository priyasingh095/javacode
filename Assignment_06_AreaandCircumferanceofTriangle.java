package practice.java;

import java.util.Scanner;

public class Assignment_06_AreaandCircumferanceofTriangle 

{
	static void AreaofTriangle()
	{
		Scanner s1 = new Scanner(System.in);
		   System.out.println("Enter the value of breadth :");
           int breadth = s1.nextInt();
		   System.out.println("Enter the value of height :");
           int height = s1.nextInt();
           double result = 0.5*breadth*height;
		   System.out.println("Area of triangle is 0.5*breadth*Height :" +result);
            
	}
	
	static void AreaofCircumferance()
	{
		Scanner s1 = new Scanner(System.in);
		   System.out.println("Enter the value of a :");
        int a = s1.nextInt();
		   System.out.println("Enter the value of b :");
        int b = s1.nextInt();
		   System.out.println("Enter the value of c :");
        int c = s1.nextInt();
        double result = a+b+c;
		   System.out.println("Circumferance of Triangle is :" +result);
		   s1.close();
	}

	

	public static void main(String[] args) 
	{

		AreaofTriangle();
		AreaofCircumferance();
		
	}

}
