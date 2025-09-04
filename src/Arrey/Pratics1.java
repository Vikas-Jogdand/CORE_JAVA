package Arrey;

import java.util.Scanner;

public class Pratics1
{



	    public static void main(String args[])
	    {
	        Scanner sc = new Scanner(System.in);

	        // Fix size array
	        int[] input = new int[5];

	        // user कडून values घ्यायच्या
	        System.out.println("Enter 5 numbers:");
	        for (int i = 0; i < 5; i++) {
	            input[i] = sc.nextInt();
	        }

	        // values print करायला
	        System.out.println("Your input numbers are:");
	        for (int i = 0; i < 5; i++) {
	            System.out.println("input[" + i + "] = " + input[i]);
	        }

	       
	    }
	}
