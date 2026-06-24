package Module1;//WAP on Array of size 4 belong to int type and copy its value into another array in reverse order			

import java.util.Arrays;

public class CopiedReverse_Array_Concept {

	public static void main(String[] args)
	
	{
		
		int serialno[]= new int[3];
		 serialno[0]= 23;
		 serialno[1]= 93;
		 serialno[2]= 53;
		 
		 int serialno1[]= new int[3];

		 
		

		 for(int i = 0,j=2;i<=2;i++,j--)
		 {
			 serialno1[j]=serialno[i];
			 
		 }

		 System.out.println("given array->"+ Arrays.toString(serialno));

		 
		 System.out.println("reverse array->"+Arrays.toString(serialno1));
	}

}
