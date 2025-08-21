package Arrey;

public class Demo
{



		
		public static void main(String[] args) 
{
			Student1 s = new Student1();
			s.setId(100);
			s.setName("Pranav");
			s.setCity("Jalna");
			s.setAge(19);

			Student1 s1 = new Student1();
			s1.setId(101);
			s1.setName("Rahul");
			s1.setCity("Risod");
			s1.setAge(17);
			

			Student1 s2 = new Student1();
			s2.setId(102);
			s2.setName("Amol");
			s2.setCity("Pune");
			s2.getAge();

//			Student s3 = new Student();
//			s3.setId(103);
//			s3.setName("Vikky");
//			s3.setCity("Mumbai");

			Student1 s4 = new Student1();
			s4.setId(104);
			s4.setName("Karan");
			s4.setCity("Washim");
			s4.setAge(18);

			Student1[] studentArray = { s, s1, s2, s4 };

			for (int i = 0; i < studentArray.length; i++) 
			{
			    //if (studentArray[i].getCity().equals("Pune"))
				if(studentArray[i].getAge()>18)
				{
			        System.out.println(studentArray[i].getId());
			        System.out.println(studentArray[i].getName());
			        
			        System.out.println(studentArray[i].getCity());
			        System.out.println(studentArray[i].getAge());
			    }
			}
	}
}
			
	