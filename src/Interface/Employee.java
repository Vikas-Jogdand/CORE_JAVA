package Interface;

public interface Employee
{
	public void printAge();
	public void printName() ;
	
	public static void xyz() {
		System.out.println("static method");	
		
	

}
	default void abc() 
	{
		System.out.println("default method");
		
	}
	public  static  void printsalary() 
	{
		System.out.println("10000");
		
	}
}
