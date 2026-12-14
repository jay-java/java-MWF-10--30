package core;

final class P {
	final int i = 10;

	final public void change() {
//		i++;
		System.out.println(i);
	}
}

class C1 extends P {
	public void change() {
		System.out.println("change in child class");
	}
}

public class P016_final {
	public static void main(String[] args) {
		P p = new P();
		p.change();
	}
}
