package Module1;

public class methodsdemo 
{

	public static void main(String[] args) 
	{
		methodsdemo d = new methodsdemo();
		String name = d.getdata();
		System.out.println(name);
		methoddemo2 d1 = new methoddemo2();
		d1.getuserdata();
		getdata1();

		
	}
	
	public String getdata()
	{
		//System.out.println("hello world");
		return "priya singh";
	}
	
	public static void getdata1()
	{
	   System.out.println("hello static world");
	}

}
