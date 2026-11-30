package core;

import java.util.Scanner;

class ABC {
	public void show() {
		System.out.println("show method in abc class");
	}
}

public class P008_UserINput {
	public static void main(String[] args) {
		System.out.println("main method");
		ABC a = new ABC();
		a.show();

		System.out.println("enter value : ");
		Scanner sc = new Scanner(System.in);
		int i = sc.nextInt();
		System.out.println(i);

	}
}
