package Inharitance;

public class Obj2 extends Objectparent
{
   public Obj2()
   {
	   System.out.println("child ");
   }
   public void printColor()
   {
	   System.out.println("child method color");
   }
   

   @Override
   public void printAge() {
	// TODO Auto-generated method stub
	super.printAge();
   }

   
}
