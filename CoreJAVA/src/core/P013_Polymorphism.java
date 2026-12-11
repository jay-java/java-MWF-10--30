package core;

//overloading
class Calc {
	public int add(int a, int b) {
		return a + b;
	}

	public int add(int a, int b, int c) {
		return a + b + c;
	}

	public int add(int a, int b, int c, int d) {
		return a + b + c + d;
	}
}

class Parent {
	public void run() {
		System.out.println("run method in parent");
	}

	public void call() {
		System.out.println("call in parent");
	}
}

class Child extends Parent {
	public void run() {
		super.run();
		System.out.println("run method in child");
	}

	public void call() {
		super.call();
		System.out.println("call in child");
	}
}

public class P013_Polymorphism {
	public static void main(String[] args) {
		Calc c = new Calc();
		int add1 = c.add(12, 23);
		System.out.println(add1);

		Child child = new Child();
		child.run();
		child.call();
	}
}
