package Arrey;

public class Countevenodd {

	public static void main(String[] args) 
	{
		int []arr= {1,2,3,4,5,6,7,8,9};
		int count=arr.length;
		int evencount=0;
		int oddcount=0;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2==0)
			{
			
				evencount++;
				
				
			}
			else
			{
				oddcount++;
			//System.out.println("count=="+count );
			}
		}
		//System.out.println(count );
		System.out.println("even number and count"  +evencount+"    "+count);
		//System.out.println(count);
		System.out.println("odd number and count "  +oddcount+"   "+count);

	}
}


