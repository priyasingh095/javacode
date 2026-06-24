package Module1;

import java.util.Scanner;

public class humaninputclass {

	public static void main(String[] args) 
	
	{
       Scanner  s1 = new Scanner (System.in);
          byte a =         s1.nextByte();
          int b =         s1.nextInt();
          short c =         s1.nextShort();
          long d =         s1.nextLong();
          boolean e =         s1.nextBoolean();
          double f =         s1.nextDouble();
          float g =         s1.nextFloat();
          String answer =         s1.next();
          
          s1.close();
	}

}
