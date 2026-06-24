package practice.java;

import java.util.Scanner;

public class Assignment_06_AreaandCircumferenceofSqaure 
{
	Scanner s1 = new Scanner(System.in);
	int a = s1.nextInt();
	static void AreaSqaure()
	
	{
		System.out.println("enter the value of a: ");
		Assignment_06_AreaandCircumferenceofSqaure m1 = new Assignment_06_AreaandCircumferenceofSqaure();
		int result = m1.a * m1.a;
		System.out.println("Area of square is : " + result);
	}
	
	static void CircumferanceofSqaure()

	{
		System.out.println("enter the value of a: ");
		Assignment_06_AreaandCircumferenceofSqaure m1 = new Assignment_06_AreaandCircumferenceofSqaure();
		int result = 4 * m1.a;
		System.out.println("Area of square is : " + result);
	}
	
	
	public static void main(String[] args) 
	{
		AreaSqaure();
		CircumferanceofSqaure();
		
	}

	
	
	
	

}
