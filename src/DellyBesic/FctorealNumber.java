package DellyBesic;

public class FctorealNumber

{
	public static int factoreal(int n)
	{
		if(n==0 ||n==1)
			return 1;
		return n*factoreal(n-1);
	}
	
	public static void main(String args[])
	{
		System.out.println(factoreal(5));
		
	}
}
