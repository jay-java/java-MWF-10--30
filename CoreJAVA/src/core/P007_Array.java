package core;

import java.util.Scanner;

public class P007_Array {
	public static void main(String[] args) {
		int i = 12;
		System.out.println(i);
		int ar[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 6, 7, 6 };
		System.out.println(ar);
		System.out.println(ar[3]);
		for (int index = 0; index < ar.length; index++) {
			System.out.println(ar[index]);
		}

		int sum = 0;
		for (int index = 0; index < ar.length; index++) {
			sum = sum + ar[index];
		}
		System.out.println(sum);
		int num = 6;
		int count = 0;
		for (int index = 0; index < ar.length; index++) {
			if (num == ar[index]) {
				count++;
			}
		}
		if (count > 0) {
			System.out.println("num matched : " + count + " times");
		} else {
			System.out.println("not matched");
		}

		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of array : ");
		int size = sc.nextInt();

		int a[] = new int[size];

		for (int index = 0; index < a.length; index++) {
			System.out.print("enter element at a[" + index + "] : ");
			a[index] = sc.nextInt();
		}

		int min = a[0];
		for (int index = 1; index < a.length; index++) {
			if (min > a[index]) {
				min = a[index];
			}
		}
		System.out.println("Min = " + min);
	}
}
