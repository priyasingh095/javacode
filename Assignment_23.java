package practice.java;//WAP to implement this() calling statement

public class Assignment_23 
{

         Assignment_23(int a,int b)
     {
        	 this("sonam");
	         int result = a+b;
	         System.out.println(result);
     }

        Assignment_23(int a , double c)
      {
	       double sum = a+c;
	       System.out.println(sum);
      }

        Assignment_23()
      {
        	this(100,200);
        	System.out.println("blank");
      }
        Assignment_23(String name)
        {
        	this(23,3.44555);
        	System.out.println("priya");
        }
        
        
	    public static void main(String[] args) 
	     {

		new Assignment_23();
		
		
		
		
		
	     }

}
