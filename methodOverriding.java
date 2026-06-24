package Module1;

class parent_class

{
	void login()
	{
		System.out.println("login with the email id");
	}
}

public class methodOverriding  extends parent_class
{
	void login()
	{
        super.login();
		System.out.println("login with the mobile number");
	}

	public static void main(String[] args)
	
	{
		methodOverriding m1= new methodOverriding();
		
         m1.login();
	}

}
