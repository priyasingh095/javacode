package Module1;

public class SIBIIB 
{

	static 
	{
		System.out.println("SIB 1"); // execution first SIB, main method , IIB and last constructor
	}
	{
		System.out.println("IIB1");

	}
	public static void main(String[] args) 
	{
		System.out.println("main method");
        new SIBIIB();
	}

}
