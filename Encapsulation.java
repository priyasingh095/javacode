package Module1;

class student_details
{
	private int age = 23;
	
	public int getAge() 
	{
		return age;
	}
	
	public void setAge(int age) //always set anything is parameterized
	{
		this.age=age; 	
	}
	
}


public class Encapsulation 
 {

	public static void main(String[] args) 
	{

		student_details s1 = new student_details();
		s1.setAge(34);
		System.out.println(s1.getAge());
		
		
		
	}

}
