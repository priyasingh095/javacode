package practice.java;

public class Assignment_16 // WAP to update a local variable in static & non-static method.

{
	
	static void add()
	
	{
		int a;
		a = 100;
		a= 200;// updated value of a
		System.out.println(a);
	}

           void Answer()
	
	{
		boolean result;
		result = true;
		result = false;// update the result value
		
		System.out.println(result);
	}
	
	public static void main(String[] args) 
	
	{
		Assignment_16 m1 = new Assignment_16 ();
		m1.Answer();
		add();
		
	}

}
