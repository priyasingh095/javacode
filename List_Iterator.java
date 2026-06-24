package Module1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class List_Iterator
{

	public static void main(String[] args) 
	{
		List<Integer>li = new ArrayList<Integer>();
		li.add(123);
		li.add(234);
		li.add(345);
		li.add(456);
		
		
		System.out.println(li);
		
		System.out.println("Iterator->forward iteration");

		
		Iterator<Integer>i1 = li.iterator();
		
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
		
          System.out.println("List Iterator->forward iteration");

		
		ListIterator<Integer>i2 = li.listIterator();
		
		while(i2.hasNext())
		
		{
			System.out.println(i2.next());

		}
		
          System.out.println("List Iterator->backward iteration");

		
		
		while(i2.hasPrevious())
			
		{
			System.out.println(i2.previous());

		}
		


	}

}
