package practice.java;


public class NSM_Program 
{
	
	public static void method1()
	
	{
		System.out.println("method1");
	}
	
    public static void method2()
	
	{
		System.out.println("method2");
	}
    
    void add ()
	 
	 {
	  int a = 10;
	  int b = 20;
	  System.out.println(a+b);

	}
	  void sub ()
	  {
		  int a = 20;
		  int b = 10;
		  System.out.println(a-b);
	  }

	public static void main(String[] args) 
	
	{
		
		NSM_Program m1 = new NSM_Program();

		method1();
		
		System.out.println("main method");
		method2();
		m1.add();
		m1.sub();	
		}

}
