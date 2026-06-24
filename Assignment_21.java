package practice.java;//WAP to create relation between multiple classes containing both static and non-static methods. Multi Level Inheritance

class Grandparents
{
	static void test1()
	{
		System.out.println("1");
	}
	
	 void test2()
	{
			System.out.println("2");

	}
}


class parents extends Grandparents
{
	static void test3()
	{
		System.out.println("3");

	}
	
	 void test4()
	{
			System.out.println("4");

	}
}

public class Assignment_21 extends parents

{

	public static void main(String[] args) 
	
	{
		Assignment_21 d1 = new Assignment_21();
		d1.test2();
		d1.test4();
		test1();
		test3();
		

	}

}
