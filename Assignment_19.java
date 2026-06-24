package practice.java;// WAP to create a relationship between two classes with static methods using the extends keyword for Single Level Inheritance.

class google1
{
	static void add()
	{
		System.out.println("addition");
	}
	
	static void sub()
	{
		System.out.println("subtraction");

	}
}

public class Assignment_19 extends google1
{

	public static void main(String[] args) 
	{
          add();
          sub();
	}

}
