import java.util.Scanner;

public class FMain_02 {
	// 월급을 넣으면 연봉을 "출력"해주는 함수
	public static void get_salary(int month) {
		System.out.println(month * 12);
	}

	// 월급을 넣으면 연봉을 '구해주는' 함수 (출력 x 계산만 하시오)
	public static int get_salary2(int month) {
		return month * 12;

	}

	// 상품의 가격을 넣으면 부가세를 구해주는 메서드
	public static int get_vat(int cost) {
		return cost / 10;
	}

	// 상품의 가격을 넣으면 부가세를 구해서 출력해주는 메서드
	public static void get_vat2(int cost) {
		System.out.println(cost * 0.1);
	}

	// Test
	// 메서드 만들어서 메인 호출 해서 사용까지
	// 1. 나이를 넣으면 인사말을 "출력" 해주는 함수(scan으로 받아서 사용)
	// 10대 : 안녕
	// 20대 : 안녕하세요
	// 30대 : 안녕하십니까

	public static void hello(int age) {
		if (age >= 30) {
			System.out.println("안녕 하십니까");
		} else if (age >= 20) {
			System.out.println("안녕 하세요");
		} else if (age >= 10) {
			System.out.println("안녕");
		}

	}

	public static void main(String[] args) {

		get_salary(500);

		System.out.println(get_salary2(200));

		System.out.println(get_vat(1000));
		get_vat2(1000);

		Scanner sc = new Scanner(System.in);
		System.out.println("나이를 입력 하세요: ");
		int age = sc.nextInt();
		hello(0);

		System.out.println("비교숫자1: ");
		int a = sc.nextInt();
		System.out.println("비교숫자2: ");
		int b = sc.nextInt();
		get_bigger(a, b);
		
		sc.close();
	}
	// 2. 숫자 2개를 넣으면 더큰수를 구해주는 함수
	// (비교할 숫자1,2를 각각 입력 받아서 처리)

	public static int get_bigger(int x, int y) {
		if (x > y) {
			return x;
		}
		return y;
//		return x>y ?x:y;
	}

}
