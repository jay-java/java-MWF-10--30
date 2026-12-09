package core;

class User {
	int id;
	String name;
	String address;

	// 1.default cons
	User() {
		System.out.println("default constructor");
	}

	// 2.parameterized
	User(int a) {
		System.out.println("a = " + a);
	}

	User(int a, String name) {
		System.out.println("a = " + a + " name = " + name);
	}

	User(int id, String name, String address) {
		this.id = id;
		this.name = name;
		this.address = address;
		System.out.println("In cons : id = " + id + " name = " + name + " address = " + address);
	}

	// 3.copy cons
	User(User u) {
		this.id = u.id;
		this.name = u.name;
		this.address = u.address;
	}

	public void showData() {
		System.out.println("In method : id = " + id + " name = " + name + " address = " + address);
	}
}

public class P010_Constructor {
	public static void main(String[] args) {
		System.out.println("main method");
		User u = new User();
		u.showData();

		User u1 = new User(120);

		User u2 = new User(120, "username");

		User u3 = new User(1, "name", "address");
		u3.showData();

		User u4 = new User(u3);
		u4.showData();
	}
}
