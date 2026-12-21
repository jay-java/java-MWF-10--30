package core;

import java.util.ArrayList;
import java.util.List;

class Emp {
	int id;
	String name;
	long contact;
	double salary;

	public Emp(int id, String name, long contact, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.contact = contact;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", contact=" + contact + ", salary=" + salary + "]";
	}

}

public class P020_ListPractical {
	public static void main(String[] args) {
		Emp e1 = new Emp(1, "emp1", 987654321, 78940.45);
		Emp e2 = new Emp(2, "emp2", 9878284321l, 23940.45);
		Emp e3 = new Emp(3, "emp3", 98767821, 3910.45);
		Emp e4 = new Emp(4, "emp4", 9876654321l, 7840.45);
		Emp e5 = new Emp(5, "emp5", 98765741, 58940.45);

		List<Emp> emp_list = new ArrayList<Emp>();
		emp_list.add(e1);
		emp_list.add(e2);
		emp_list.add(e3);
		emp_list.add(e4);
		emp_list.add(e5);
		
		System.out.println(emp_list);
		
		for(Emp e: emp_list) {
			System.out.println(e);
		}
	}
}
