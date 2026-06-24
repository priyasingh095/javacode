package programPractice;

import java.util.Scanner;

public class ScannerTableof5 
{

	public static void main(String[] args)
	{
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Table of : ");
		int t = sc.nextInt();
		
		System.out.println("Table of " + t);
		for(int i = 1 ; i<=10;i++)
		{
			System.out.println(t+"*"+i+"="+t*i);
		}


	}

}
