package practice.java;//WAP to create a relationship between two classes with non static methods using the extends keyword for Single Level Inheritance.

class Amazon123
{
	   void add()
	{
		System.out.println("addition");
	}
	
	   void sub()
	{
		System.out.println("subtraction");

	}
}

public class Assignment_20 extends Amazon123
{

	public static void main(String[] args) 
	
	{
		Assignment_20 s1 = new Assignment_20();
		
        s1.add();
        s1.sub();
	}

}
