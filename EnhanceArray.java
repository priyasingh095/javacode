package practice.java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EnhanceArray 
{

	public static void main(String[] args) 
	{

//		String[] name = {"priya","Shubham","Prisha","Shaurya"};
//		for(String s:name)
//		{
//			System.out.println(s);
//		}

		int[] number = {1,2,3,4,5,6,7,8,9,10};//divisible by 2
		for(int i = 0 ; i<number.length;i++)
		{
			if(number[i] %2==0)
			{
				System.out.println(number[i]);
				
				break;
				
			}
				else
				{
					System.out.println(number[i] + "is not multiple of 2");

				}

			}
		
		ArrayList<String> a = new ArrayList<String>();
		a.add("priya");
		a.add("Singh");
		a.add("Course");
		a.add("Selenium");
		System.out.println(a);
		//System.out.println(a.remove(0));
		//System.out.println(a.get(2));
		System.out.println("*******************************************");
		for(int i = 0; i<a.size();i++)
		{
          System.out.println(a.get(i));
		}
		System.out.println("*******************************************");

		for(String value:a)
		{
	          System.out.println(value);

		}
		
		// to check item is present on the Arraylist
		
		System.out.println(a.contains("Course"));
		
		}
	
	//convert normal array to arraylist
	
	String[] name = {"priya","Shubham","Prisha","Shaurya"};
	List<String> arrayname = Arrays.asList(name);
	
	}


