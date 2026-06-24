package practice.java;

import java.util.Scanner;

public class Assignment_06_AreaandcircumferanceofReactangle 
{
   static void AreaofReactangle()
   {
	   Scanner s1 = new Scanner(System.in);
	   System.out.println("Enter the value of lenght :");
       int lenght = s1.nextInt();
	   System.out.println("Enter the value of width :");
	   int width = s1.nextInt();
	   int result = lenght * width;
	   System.out.println("Area of reactangle is lenght*breath :"+ result);

 }
   static void circumferenceofReactangle()
   {
	   Scanner s1 = new Scanner(System.in);
	   System.out.println("Enter the value of lenght :");
       int lenght = s1.nextInt();
	   System.out.println("Enter the value of width :");
	   int width = s1.nextInt();
	   int result = 2*(lenght + width);
	   System.out.println("circumference of reactangle is lenght*breath :"+ result);
	   
	   s1.close();

   }

   
   
   public static void main(String[] args)
   
   {
	
	   AreaofReactangle();
	   circumferenceofReactangle();
   
	   
	   
   }
	
	
	
	
}
