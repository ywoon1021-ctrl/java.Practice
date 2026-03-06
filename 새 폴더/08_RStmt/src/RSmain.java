import java.util.Iterator;

public class RSmain {
	public static void main(String[] args) {

		// 반복문 repeat stmt

		// for (초기화; 조건; 증감식){ 반복될 코드}

		// 반복 횟수가 명확하면 for

		for (int i = 0; i < 3; i++) {
			System.out.println("aa");
		}

		System.out.println("--------");
		// 생김새 비교
		// 반복횟수가 명확하지 않을때 while

		int a = 0;
		while (a < 3) {
			System.out.println("iii");
			a++;
		} // 조건이 true 일때 반복

		// ㅋㅋㅋ를 3번 출력하시오
		for (int i = 0; i < 3; i++) {
			System.out.println("ㅋㅋㅋ");
		}

		for (int i = 0; i < 6; i += 2) {
			System.out.println("ㅐㅐ");
		}

		for (int i = 0; i < -1; i++) {
			System.out.println("ㅑㅑ");
		}
		System.out.println("-------------------");
		for (int i = 0; i < 7; i += 2) {
			System.out.print(i + " ");
		}

		System.out.println();
		for (int i = 0; i < 7; i++) {
			if (i % 2 == 0)
				System.out.print(i + " ");
		}

		System.out.println("-----------------");

		// 1+2+3+4+....10=55
		int total = 0;
		for (int i = 1; i < 11; i++) {
			total = total + i;
			// total += i;
		}
		System.out.println("총합:" + total);

		// 1+2+3+4+5+6+7...342?

		int total2 = 0;
		for (int i = 1; i < 343; i++) {
			total2 += i;
		}
		System.out.println("총합:" + total2);

		System.out.println("----------------");
		// 1*2*3*4*5=>? 120

		// 1*2*3*4*5*6 20

		long total3 = 1;
		for (int i = 1; i <= 20; i++) {
			total3 = total3 * i;
		}
		System.out.println("총곱:" + total3);

		// 구구단 2단 출력
		// 2*1 =2
		// 2*2 =4
		// 2*3 =6
		// 2*4 =8
		// 2*5 =10
		// 2*6 =12

		for (int i = 1; i < 10; i++) {
			System.out.printf("2 X %d = %d\n", i, i * 2);
		}

		// 1. 3단 인데 홀수만 곱한것
		// 3*1 =3
		// 3*3 =9
		// 3*5 =15
		// 3*7 =21
		System.out.println("----------------");
		for (int i = 1; i < 10; i++) {
			if (i % 2 == 1) {
				System.out.printf("3 X %d = %d\n", i, i * 3);
			}
		}
		// 2. 아래 딱 3개만 나오게
		// 4X9= 36
		// 4X6= 24
		// 4X3= 12
		System.out.println("-------------");

		for (int i = 10; i > 1; i--) { // i-=3도 가능 하다
			if (i % 3 == 0) { // 963=> 1*9,6,3
				System.out.printf("4 X %d = %d\n", i, i * 4);
			}
		}
		System.out.println("-------------");

		// 1.
		// z
		// zz
		// zzz
		// zzzz
		// zzzzz
		// 5*5
		for (int i = 1; i < 6; i++) {

			for (int j = 0; j < i; j++) {
				System.out.print("z");
			}
			System.out.println();

		}
		System.out.println("============");

		// 2.
		// zzzz
		// zzz
		// zz
		// z
		for (int i = 0; i < 6; i++) {
			// 1

			for (int j = 6; j > i; j--) {
				System.out.print("z");
			}
			System.out.println();
		}
		System.out.println("========");

		// 3.
		// z
		// z
		// zz
		// zz
		// zzz

		for (int i = 0; i < 7; i++) {

			for (int j = 0; j < i; j += 2) {
				System.out.print("z");
			}
			System.out.println();
		}
		System.out.println("==============");

		// 4.
		// z
		// z
		// z
		// z
		// z
		// z

		for (int i = 0; i < 6; i++) {

			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}
			System.out.println("z");
		}
		System.out.println("==============");

		// 5.
		// z
		//
		// z
		//
		// z
		//
		// z
		for (int i = 0; i < 6; i++) {

			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}
			System.out.println("z\n");
		}
		System.out.println("==============");

		for (double i = 0; i <= 2; i += 0.5) {
			for (int j = 0; j <= i; j++) {
				System.out.print("z ");
			}
			System.out.println();
		}
		System.out.println("------------");

	}

}
