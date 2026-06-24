package Module1;
import java.util.Arrays;
public class RemoveDuplicatesString {
public static void main(String[] args) {
				String str = "priya";
				char []c = str.toCharArray();
				Arrays.sort(c);
				System.out.println(c);
				int j = 0;
				for(int i=0;i<c.length -1;i++)
				{
					if(c[i]!=c[i+1])
					{
						c[j++]=c[i];
					}
					
				}
				c[j++]= c[c.length-1];
				char [] uni_char = new char[j];
				for(int i =0;i<j;i++)
				{
					uni_char[i]=c[i];
				}
				System.out.println(Arrays.toString(uni_char));
			}

		

	}


