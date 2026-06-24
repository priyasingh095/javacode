package Module1;//compare 1 array equals to another array

import java.util.Arrays;

public class Array_Program 
{

	public static void main(String[] args) 
	{


		int array1[]=new int [4];
		int array2[]=new int [4];
		
		array1[0]= 20;
		array1[1]= 30;
		array1[2]= 40;
		array1[3]= 50;

		array2[0]= 20;
		array2[1]= 30;
		array2[2]= 60;
		array2[3]= 50;
		
		System.out.println("the first is array is ->"+Arrays.toString(array1));
		System.out.println("the first is array is ->"+Arrays.toString(array2));

		boolean answer = array1.equals(array2);
		
		
		System.out.println(answer);




	}

}
