package Collectionjava;

import java.util.ArrayList;
import java.util.List;

public class SizeofArray 
{
	public static void main(String args[])
	{
		List <String> name=new  ArrayList<String>();
		name.add("vicky");
		name.add("ram");
		name.add("rani");
		
		name.size();
		System.out.println(name.size());
		name.add("ram");
		name.add("prachi");
		name.add("pratisha");
		System.out.println("add list"+name);
		
	}

}
