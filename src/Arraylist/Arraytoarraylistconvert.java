package Arraylist;

import java.util.Arrays;
import java.util.List;

public class Arraytoarraylistconvert
{
	public static void main(String args[])
	{
		Integer [] array= {1,2,3,4,5,6,7};
		List <Integer> lc=Arrays.asList(array);
//		lc.add(134);
		System.out.println(lc.toString());
//		System.out.println(lc);
		
	}

}
