package practice.java;

public class Assignment_07 
{

	
	static void Addition(int a , int b)
	
	{
		
		int Result = a + b;
		
		System.out.println(Result);
		
	}
	
	static void Addition(int a , double b)

	{
		double sum = a + b;

		System.out.println(sum);

		
	}
	
	 void Addition(int a , float b)

	{
		float sum = a + b;

		System.out.println(sum);

		
	}
	
	
	
	public static void main(String[] args) 
	
	{
		Assignment_07 a1 = new Assignment_07();
		a1.Addition(45,23.99f);
	  
		Addition(12,23);
		
		Addition(34,23.55);

	}

}
