package Module1;

public class MethodOverloading

{
	  static void add (int a , int b)
	  {
		  
		  int sum = a+b;
		  System.out.println(sum);
	  }
	
	  static void add (double a , int b)
	  {
		  
		  double sum = a + b;
		System.out.println(sum);  
	  }
	  
	  
	  static void add (double a , double b)
	  {
		  
		  double sum = a + b;
		System.out.println(sum);  
	  }
	  
	  
	   void add (double a)
	  {
		  
		  double sum = a + 12;
		System.out.println(sum);  
	  }
	public static void main(String[] args) 
	
	
	{
		MethodOverloading m1 = new MethodOverloading();
	
		m1.add(12.23,12);
		add(10,120);
		add(90.12,12);
		add(90.12,12.45);
		
	}
	
	
	
	
	
}
