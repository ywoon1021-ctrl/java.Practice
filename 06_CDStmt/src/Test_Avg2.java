import java.util.Scanner;



public class Test_Avg2 {
	public static void main(String[] args) {
		// 성적 평균 점수와 등급을 알려주는 프로그램
		Scanner sc = new Scanner(System.in);
		// 1. 입력 받기 (중간 기말) -int 로
		System.out.println("중간:");
		int mid = sc.nextInt();
		if (mid > 100) {
		//	System.err.println("100이하의 숫자를 입력하시오");
		}

		System.out.println("기말:");
		int fin = sc.nextInt();
		if (fin > 100) {
		//	System.err.println("100이하의 숫자를 입력하시오");
		}
		
		// 2. 평균 점수 구하기
		int a = (mid + fin) / 2;
		System.out.println("평균:" + a);

		// (중간 + 기말 )/2
		String grade ="F";
		
		if (a >= 90) {
			grade ="A";
		} else if (a >= 80) {
			grade ="B";
		} else if (a >= 70) {
			grade ="C";
		} else if (a >= 60) {
			grade ="D";
		} {			
			
			// 3. 판정
			System.out.println("평점: " + a);
			System.out.println("등급: " + grade );
		}
		// 90점이상 A
		// 80점이상 B
		// 70점이상 C
		// 60점이상 D
		// 나머지 F
		// 4. 결과 출력
		// 100 이상의 숫자가 입력 되지 않도록해보자

		
		
		
		
		
		
		
		
		
		
	}
}
