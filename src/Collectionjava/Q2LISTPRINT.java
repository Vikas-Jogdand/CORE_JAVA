package Collectionjava;

import java.util.ArrayList;
import java.util.List;

public class Q2LISTPRINT 
{
	 public static void main(String  args[])
	 {
		List <String>name=new ArrayList<String>();
		
		name.add("vicky")	;
		name.add("rahul");
		name.add("priti");
		System.out.println(name);
		name.remove(1);
		System.out.println(name);
		name.get(3);
		System.out.println(name);


		}
}
