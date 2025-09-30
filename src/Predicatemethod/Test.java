package Predicatemethod;

import java.util.function.Predicate;

public class Test 
{
	public static void main(String args[])
	{
		Predicate<Integer> p=x->  x%2==0;
			
		boolean result=p.test(25);
		System.out.println(result);
		
		
		
		Predicate<String> pb=y-> y.startsWith("A");
		System.out.println(pb.test("monday"));
	}

}
