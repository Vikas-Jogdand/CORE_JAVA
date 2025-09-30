package Filehandling;

import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.*;

public class TextFilereader {
	public static void main(String args[])
	{
		String filepath="C:\\Users\\jogda\\OneDrive\\Desktop\\read\\vicky.txt";
		
		
		try {		
			BufferedReader reader = new BufferedReader(new FileReader(filepath));		
		String line;			
		while ((line = reader.readLine()) != null) {				
			System.out.println(line);			
			}
		} catch (IOException e)
		{			
			e.printStackTrace();
		}
			
		
		
		
		
		
		
		
	}
	
	

}
