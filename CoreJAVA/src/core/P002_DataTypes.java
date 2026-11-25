package core;

public class P002_DataTypes {
	public static void main(String[] args) {
		// numeric-whole -> byte,short,int,long
		byte b = 127; //1
		System.out.println("byte b = " + b);
		short s = 32767; //2
		System.out.println(s);
		int i = 1; //4
		System.out.println(i);
		long l = 1; //8
		System.out.println(l);
		// numeric-decimals -> float,double
		float f = 3.144867878f; //4
		System.out.println(f);
		double d = 3.14; //8
		// char -> char
		char c = 'a';
		System.out.println(c);
		// boolean -> boolean
		boolean flag = true;
		System.out.println(flag);
	}
}
