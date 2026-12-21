package core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class P019_List {
	public static void main(String[] args) {
		// <generics>
		int a[] = { 1, 2, 3, 4, 5 };
		for (int index = 0; index < a.length; index++) {
			System.out.println(a[index]);
		}
//		List<Integer> list = new ArrayList();
		List list = new ArrayList();
		list.add(1);
		list.add("java");
		list.add(346.456);
		list.add(true);
		list.add('h');
		list.add(346346346);
		list.add(1);
		list.add("python");
		System.out.println(list);
		list.add("new data");
		System.out.println(list);
		System.out.println(list.size());

		Iterator itr = list.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}

}
