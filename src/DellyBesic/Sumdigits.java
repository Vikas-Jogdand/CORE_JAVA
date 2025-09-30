package DellyBesic;

public class Sumdigits
{
	public static void main(String args[])
	{
		int num=919191;
		int sum=0;
		while(num!=0)
		{
			sum +=num%10;
			num/=10;
			
		}
		System.out.println("sum off digits:"+sum);
	}
}
