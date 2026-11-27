package core;

public class P006_Pattern {
	public static void main(String[] args) {
		for (int i = 1; i <= 3; i++) { // row
			for (int j = 1; j <= 3; j++) { // column
				System.out.print("*");
			}
			System.out.println();
		}

		for (int i = 1; i <= 5; i++) { // row
			for (int j = 1; j <= i; j++) { // column
				System.out.print("*");
			}
			System.out.println();
		}

		for (int i = 1; i <= 5; i++) { // row
			for (int j = 1; j <= i; j++) { // column
				System.out.print(i);
			}
			System.out.println();
		}

		for (int i = 1; i <= 5; i++) { // row
			for (int j = 1; j <= i; j++) { // column
				System.out.print(j + " ");
			}
			System.out.println();
		}

		int counter = 1;
		for (int i = 1; i <= 5; i++) { // row
			for (int j = 1; j <= i; j++) { // column
				System.out.print(counter + " ");
				counter++;
			}
			System.out.println();
		}

		for (int i = 1; i <= 5; i++) { // row
			for (int s = 4; s >= i; s--) {
				System.out.print(" ");
			}
			for (int j = 1; j <= i; j++) { // column
				System.out.print("* ");
			}
			System.out.println();
		}

		for (int i = 1; i <= 4; i++) { // row
			for (int s = 1; s <= i; s++) {
				System.out.print(" ");
			}
			for (int j = 4; j >= i; j--) { // column
				System.out.print("* ");
			}
			System.out.println();
		}

	}
}
