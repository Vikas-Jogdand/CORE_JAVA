package stringPro;

public class Stringallmthod
{
	public static void main(String args[])
	{
		String name="vicky patil";
		String id="vicky patil";
		System.out.println(name.length());
		System.out.println(name.charAt(2));
		System.out.println(name.codePointAt(2));
		System.out.println(name.codePointBefore(2));
		System.out.println(name.codePointCount(1, 6));
		System.out.println(name.compareTo(id));
		System.out.println(name.compareToIgnoreCase(id));
		System.out.println(name.concat(id));
		System.out.println(name.contains(id));
		System.out.println(name.contentEquals(id));	
		System.out.println(name.endsWith(id));
		System.out.println(name.equals(id));
		System.out.println(name.formatted(id));
		System.out.println(name.hashCode());	
		
		
	}

}
