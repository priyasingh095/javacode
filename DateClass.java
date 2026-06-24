package Module1;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateClass 
{

	public static void main(String[] args) 
	{

		Date d1 = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");

        String currentTime = sdf.format(d1);

        System.out.println(currentTime);
	

	}

}
