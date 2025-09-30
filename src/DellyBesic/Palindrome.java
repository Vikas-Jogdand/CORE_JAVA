package DellyBesic;

public class Palindrome 
{
	public static void main(String args[])
	{
		String str="121";
		String rev="";
		for(int i=str.length()-1;i>=0;i--)
		{
			rev +=str.charAt(i);
		}
		System.out.println(str.equals(rev)?"palindrome":"not palindrome");
	}
	

}
