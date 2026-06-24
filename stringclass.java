package Module1;
//mutable -> can be changed
//Immutable -> can't be changed


public class stringclass {

	public static void main(String[] args) 
	{

		String name = "Priya";// you created a string
		System.out.println(name.concat("singh"));// you created another string
				System.out.println(name);
				// Immutable -> can't be changed
				

				StringBuilder s1 = new StringBuilder("Shubham");
				System.out.println(s1.append("singh"));
				System.out.println(s1);
				// mutable -> can be changed
				
				String a = "Automation";
				char a1 = a.charAt(4);
				System.out.println(a1);
				
				String d = "Prisha singh";
				System.out.println(d.substring(7));
				
				
				String c = "mannat house";
				System.out.println(c.substring(0,6));
				
				String space = "Manual class";
				System.out.println(space.trim());
				
				String space1 = "   Manual class";
				System.out.println(space1);
                System.out.println(space1.trim());
                
                
                String space2 = "   Manual class    ";
				System.out.println(space2);
                System.out.println(space2.trim());
                
                String name1 = "   Manual class    ";
				System.out.println(name1.toUpperCase());//touppercase

				 String name2 = "   Manual class    ";
					System.out.println(name2.toLowerCase());//tolowercase
					
					String name3= "Prisha ";
					System.out.println(name3.length());//length
					
					String name4= "Prisha ";
					String name5= "radha ";
                  System.out.println(name4.contains(name5));//contains
                  
                  String name6= "Prisha ";
					String name7= "Prisha ";
                System.out.println(name6.equals(name7));// equals method
                

                String name8= "Shaurya ";
                System.out.println(name8.replace('S', 'm'));// replacechar
                
                String name9= "Shaurya ";
                System.out.println(name9.replace("Shaurya", "Testing"));// replacecharsequence
                
                String name10= "Shaurya 10";
                System.out.println(name10.replaceAll(name10, space));// replaceall
                
                
                
                
                
                  
                  
				
				
	}

}
