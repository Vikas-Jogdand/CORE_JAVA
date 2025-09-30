package DellyBesic;

import java.util.Scanner;

public class RevrsceString 
{
	public static void main(String args[])
	{
		 System.out.println("enter the name");
		 Scanner sc=new Scanner(System.in);
		    String name=sc.next();
		 String reversed=new StringBuilder(name).reverse().toString();
				 System.out.println(reversed);	
				 }

}
