package Module1;

public class Constructs_Overloading // This Calling Statement used in case of constructor Overloading

{
	Constructs_Overloading(int a)
	
	{
		this("sonali");
		System.out.println("Constructor with int number");
	}
	Constructs_Overloading()
	{
		this(100);
		System.out.println("Constructor with non para");

	}
	
	Constructs_Overloading(String name)
	{
		
		System.out.println("Constructor with String name ");

	}
	public static void main(String[] args) 
	
	
	{
		
		Constructs_Overloading a1 = new Constructs_Overloading();

	}

}
