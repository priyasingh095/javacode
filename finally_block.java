package Module1;

public class finally_block 
{
	
	public static void main(String[] args) 

	
	{
		try
		{
		int a = 1/0;
		
		System.out.println(a);
		
		
		}
		
		// can this 1 is come from parent class?--> its possible
		// can this 0 is come from grant parent class?--> its possible
		
		// 1/1= 1
		// 1/0= infinity
		// 0/1 = 0
        catch(ArithmeticException a1 )
		
		{
        	System.out.println("handled the exception");
		}
		
		finally
		{
        	System.out.println("it will the exceute");

			
		}
	}
	
	
	
	

}
