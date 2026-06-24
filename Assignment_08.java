package practice.java;

public class Assignment_08 

{
	Assignment_08(int a,int b)
	{
		int result = a+b;
		System.out.println(result);
	}
	
	Assignment_08(int a , double c)
	{
		double sum = a+c;
		System.out.println(sum);
	}

	public static void main(String[] args) 
	
	{

		new Assignment_08(22,45);
		
		new Assignment_08(22,40.55);

		
	}

}
