package Module1;

public class World // constructor overloading

{
	World (int a)
	{
		
		System.out.println("constructor intput 1");
	}
	
	World ()
	{
		
		System.out.println("constructor intput 2");

	}
	
	World (boolean a1, boolean b2 , char gender , String name)
	{
		
		System.out.println("constructor intput 3");

	}
	public static void main(String[] args)
	
	{
       new World (25);
       new World ();
       new World (false ,true ,'m', "Priya");
       
	}

}
