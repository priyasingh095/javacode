package practice.java;

public class Assignment_18 {

	public static void main(String[] args) 
	{

	     for(int i =1;i<=5;i++)
        {
	    	 System.out.println("Area of Circle");
	    	 
	    	 double radius = Math.random();
			double area = Math.PI*radius*radius;
	    			 
	          System.out.println(area);
        }
	     
	     for(int i =1;i<=5;i++)
	     {

	    	 System.out.println("Circumference of Circle");
		double radius = Math.random();
		 
		double CircumferenceofCircle=2*Math.PI*radius;
		 System.out.println(CircumferenceofCircle); 
		 
	     }

	}

}
