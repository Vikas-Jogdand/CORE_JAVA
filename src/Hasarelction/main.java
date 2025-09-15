package Hasarelction;

public class main 
{
	public static void main(String args[])
	{
		Student s=new Student();
		s.setCity("parbhani");
		s.setId(143);
		s.setName("vicky");
		
		
		
		
		Personaldetels p=new Personaldetels ();
		s.getDetails();
		System.out.println(s.toString());
		
		
		
		System.out.println(s.getCity());
		System.out.println(s.getId());
		System.out.println(s.getName());
		System.out.println(s.getDetails().getFathername());
		System.out.println(s.getDetails().getMothername());
		
		

		
	}

}
