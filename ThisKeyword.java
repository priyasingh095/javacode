package Module1;

public class ThisKeyword 
{
	
	String name ;
	int rollno;
	double salary;

	
	void student_details(String name, int rollno,double salary)
	{
		System.out.println("student Details name is" + name);
		System.out.println("rollno" + rollno);
		System.out.println("salary is " + salary);
		this.name=name;
		this.rollno=rollno;
		this.salary=salary;

     }


	public static void main(String[] args) 
	{
		
		
		ThisKeyword t1 =new ThisKeyword();
		t1.student_details("priya",25,12.4);
		
		System.out.println(t1.name);
		System.out.println(t1.rollno);
		System.out.println(t1.salary);

		
		

	}

}
