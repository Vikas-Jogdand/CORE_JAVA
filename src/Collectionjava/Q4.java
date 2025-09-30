package Collectionjava;

import java.util.ArrayList;

public class Q4 
{
	public static void main(String args[])
	{
		ArrayList<String> name=new ArrayList<String>();
		name.add("vicky");
		name.add("harshal");
	    name.add("rahul");
	    System.out.println(name);
	     String getrezelt=name.get(1);
	     System.out.println(getrezelt);
	     name.reversed();
	     System.out.println(name);
	     name.size();
	     System.out.println(name.size());
	     name.remove(2);
	     System.out.println(name);
	
	}

}
