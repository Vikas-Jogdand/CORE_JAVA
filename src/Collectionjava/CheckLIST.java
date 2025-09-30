package Collectionjava;

import java.util.ArrayList;
import java.util.jar.Attributes.Name;

public class CheckLIST 
{
	public static void main(String args[])
	{
		ArrayList<String> list=new ArrayList<String>();
		  
		
		list.add("vicky");
		list.add("prachi");
		list.add("pratisha");
		list.add("nikita");
		String element="prachi";
		
		
		if(list.contains(element))
		{
			System.out.println("list exit in element"   +   element);
			
			
			
		}
		else
		{
			System.out.println("not exits in arraylist");
		}
	}

}
