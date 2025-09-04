package Arrey;

public class Pratics2{
    
  
    public static int findMax(int[] arr) 
    {
        int minimum= arr[0]; 
        
        for (int i = 1; i < arr.length; i++) 
        {
            if (arr[i] < minimum)
            {
                minimum = arr[i];   
            }
        }
        
        return minimum; 
    }
    
    public static void main(String[] args)
    {
        int[] numbers = {12, 45, 2, 67, 34, 89, 23};
        
        int minimumNumber = findMax(numbers); 
        
        System.out.println("Maximum number in array is: " + minimumNumber);
    }

	
		}



