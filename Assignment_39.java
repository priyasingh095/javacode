package Module1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Assignment_39 
{

	public static void main(String[] args) 
	
	{
		
		List li = new ArrayList();
		li.add(234);
		li.add(567);
		li.add(765);
		li.add(344);
		li.add(876);
		
		System.out.println(li);
		
		Iterator i1 = li.iterator();
		
		while(i1.hasNext())
		
		{
			System.out.println(i1.next());
		}
		

	}

}
