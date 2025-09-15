package Expectionhandling;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Demo4 
{
public static void main(String args[])
{
	Demo4 d=new Demo4();
	try {
		d.anythig();
	
	}
	catch(FileNotFoundException e){
		e.fillInStackTrace();
		
		
	}
	
}
public void anythig()throws FileNotFoundException
{
	Demo4 d=new Demo4();
	d.somthing();
	
}
public void somthing() throws FileNotFoundException
{
	FileReader reader=new FileReader("abc.txt");
}



}
