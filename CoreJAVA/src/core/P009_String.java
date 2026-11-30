package core;

public class P009_String {
	public static void main(String[] args) {
		char c[] = { 'j', 'a', 'v', 'a' };
		System.out.println(c);
		String name = "java technology is best to learn";
		System.out.println(name);
		System.out.println(name.length());
		System.out.println(name.charAt(30));
		String s = "java";
		String s1 = "jAva";
		System.out.println(s.concat(s1));
		// String is immutable in java
		System.out.println(s);
		System.out.println(name.startsWith("jav"));
		System.out.println(s.compareTo(s1));
		System.out.println(s.compareToIgnoreCase(s1));

		System.out.println(s.equals(s1));
		System.out.println(s.equalsIgnoreCase(s1));

		System.out.println(s.toLowerCase());

		String s2 = " ";
		System.out.println(s2.isBlank());
		System.out.println(s2.isEmpty());
	}
}
