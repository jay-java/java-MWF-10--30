package core;

class Stu {
	static {
		System.out.println("static block of Student class");
	}
	int id;// 4
	String name; // len char
	double per; // 8
	// variable
	static String cname = "XYZ"; // 3

	Stu(int id, String name, double per) {
		this.id = id;
		this.name = name;
		this.per = per;
	}

	public void showData() {
		System.out.println("id = " + id + " name = " + name + " per = " + per);
	}

	public static void staticMethod() {
		System.out.println("static method");
	}
}

public class P011_Static {
	// static block
	static {
		System.out.println("static block of main method");
	}

	public static void main(String[] args) {

		// method
		Stu s1 = new Stu(1, "stud1", 76.567);
		s1.showData();
		Stu s2 = new Stu(2, "stud2", 79.567);
		s2.showData();
		Stu.staticMethod();
	}
}
