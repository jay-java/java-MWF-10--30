package core;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class P021_Set {
	public static void main(String[] args) {
		Set set = new HashSet();
		set.add(1);
		set.add("java");
		set.add(3546.456);
		set.add('a');
		set.add(345);
		set.add(1);
		System.out.println(set);

		Iterator itr = set.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
