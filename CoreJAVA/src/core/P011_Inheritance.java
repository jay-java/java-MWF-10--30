package core;

//OOPS
//1.Inheritance
//2.Polymorphism
//3.Abstraction
//4.Encapsulation

//1.single
class A{
	public void classA() {
		System.out.println("class A function");
	}
}
class B extends A{
	public void classB() {
		System.out.println("class B function");
	}
}
//2.Multilevel
class C extends B{
	public void classC() {
		System.out.println("class C function");
	}
}

//3.Multiple -> ambiguity
//4.hierarchical
class D extends A{
	public void classD() {
		System.out.println("class D function");
	}
}

//5.hybrid
public class P011_Inheritance {
	public static void main(String[] args) {
		B b = new B();
		b.classA();
		b.classB();
		
		C c= new C();
		c.classA();
		c.classB();
		c.classC();
		
		D d= new D();
		d.classA();
		d.classD();
	}
}
