package core;

public class P005_Loop {
	public static void main(String[] args) {
		// 1.for
		for (int i = 1; i <= 10; i++) {
			System.out.println(i);
		}
		for(int i=5;i>=1;i--) {
			System.out.println(i);
		}
		// 2.while
		int j = 1;
		while (j <= 5) {
			System.out.println(j);
			j++;
		}
		int j1= 5;
		while(j1>=1) {
			System.out.println(j1);
			j1--;
		}
		// 3.do while
		int k = 1;
		do {
			System.out.println(k);
			k++;
		} while (k <= 5);
		// 4.for each
	}
}
