package Overriding;

public class Overrideingparent
{
	 public   int id=143;
	public Overrideingparent()
	{
		
		
		
	}
	
	public void printname()
	{
		System.out.println("parent method");
	    System.out.println(this.id);
		this.printage();
		
		
	}
	
		
	
	public void printage()
	{
		System.out.println("age parent");
	}
	

}
