package Filehandling;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("place entwer the your name");
		String name=sc.next();
		System.out.println("plz enter your boorth");
		int year =sc.nextInt();
	
		String username=name+year;
		System.out.println(username);
		
		
		String directorypath="C:\\Users\\jogda\\OneDrive\\Desktop";
		String Filename="usercreate.txt";
		
		
		File file=new File(directorypath+""+Filename);
		
		
		try {
			if(file.createNewFile())
			{
				System.out.println("file created");
			}
			else
			{
				System.out.println("file exist");
			}
			
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}

		
		
		
	}

}
