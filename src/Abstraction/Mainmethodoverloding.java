package Abstraction;

 class Mainmethodoverloding
{
	  public static void main(String n[])
	
	{
		System.out.println("main method"+n);
		Mainmethodoverloding h2=new Mainmethodoverloding();
//	h2.main("vicky");
	h2.main(143, "patil");
	}
	
	
	private static void main(int a,String id)
	{
		System.out.println("overloding method");
		System.out.println(+a +id);
	}

}
