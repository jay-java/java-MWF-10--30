package core;

class Student {
	private int id;
	private String name;
	private long contact;

	Student() {
	}

	Student(int id, String name, long contact) {
		this.id = id;
		this.name = name;
		this.contact = contact;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setContact(long contact) {
		this.contact = contact;
	}

	public long getContact() {
		return contact;
	}

	@Override
	public String toString() {
		return "id = " + id + " name = " + name + " contact = " + contact;
	}

}

public class P015_Encapsulation {
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.setId(1);
		s1.setName("java");
		s1.setContact(98765431);
		System.out.println(s1.getId());
		System.out.println(s1.getName());
		System.out.println(s1.getContact());
		System.out.println(s1);
		Student s2 = new Student(2, "python", 9865310);
		System.out.println(s2);
	}
}
