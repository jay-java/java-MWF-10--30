package core;

public class P003_Operators {
	public static void main(String[] args) {
		// 1.assignment -> =,+=,-=,*=,/=
		int i = 10;
		i += 10; // i = i+10
		System.out.println(i);

		i -= 5;
		System.out.println(i);

		i *= 2;
		System.out.println(i);

		i /= 2;
		System.out.println(i);

		// 2.Arithmetic -> +,-,*,/,%
		System.out.println(10 + 2);
		System.out.println(10 - 2);
		System.out.println(10 * 2);
		System.out.println(10 / 2);
		System.out.println(10 % 2);

		// 3.Unary -> ++,--
		int a = 1;
		a++;
		System.out.println(a);

		int b = a++;
		System.out.println("b = " + b);

		// 4.Comparison/conditional -> >,>=,<,<=,==,!=
		System.out.println(10 > 2);
		System.out.println(10 < 2);
		System.out.println(10 >= 2);
		System.out.println(10 <= 10);
		System.out.println(10 == 12);
		System.out.println(10 != 2);
		
		//5.logical -> &&,||,!
		
	}
}
