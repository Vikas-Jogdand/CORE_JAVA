package Collectionjava;

import java.util.ArrayList;
import java.util.List;

public class List1 
{
	public static void main(String args[])
	{
		List <String> name=new ArrayList<String>();
		
		name.add("vicky");
		name.add("harshal");
		name.add("vitthal");
		System.out.println("array in collction"+name);
		name.remove(1);
		System.out.println("array in collction"+name);
        name.getFirst();
	}

}
