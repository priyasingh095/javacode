package Module1;

public class NSMProgram // calling non static method with the help the referance variable// syntax CN Ref variable = new CN ();

{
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
	  
	   void multi ()
	   {
		   int a = 10;
		   int b = 5;
		   System.out.println(a*b);
	   }
	
	
	public static void main(String[] args) 
	{
      
		NSMProgram m1 = new NSMProgram();
		m1.add();
		m1.sub();
		m1.multi();
	}

}
