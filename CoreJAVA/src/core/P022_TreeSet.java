package core;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class P022_TreeSet {
	public static void main(String[] args) {
		Set set = new TreeSet();
		set.add(1);
		set.add(324);
		set.add(3546);
		set.add(-9687);
		set.add(0);
		set.add(5671);
		System.out.println(set);

		Iterator itr = set.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
