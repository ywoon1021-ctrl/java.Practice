import java.util.Scanner;

public class Test_777 {
	public static void main(String[] args) {
	
		//test
		//비밀번호를 만들자
		//비밀번호가 일치하면 통과 
		//불일치한면 불통
		//
		
/*Scanner sc = new Scanner(System.in);
		
		System.out.println("비밀번호를 입력 하시오(숫자만)");
		String pass = sc.nextLine();
		System.out.println("비밀번호를 재입력 하시오(숫자만)");
		String pass2 = sc.nextLine();
		
		if (pass.equals(pass2) ) {
			System.out.println("ok");
		}else {
			System.out.println("not");
}*/
	
		// 성적 평균 점수와 등급을 알려주는 프로그램
		// 1. 입력 받기 (중간 기말) -int 로
		//	System.err.println("100이하의 숫자를 입력하시오");
		//	System.err.println("100이하의 숫자를 입력하시오");
		// 2. 평균 점수 구하기
		// (중간 + 기말 )/2
		// 3. 판정
		// 90점이상 A
		// 80점이상 B
		// 70점이상 C
		// 60점이상 D
		// 나머지 F
		// 4. 결과 출력
		
		Scanner sc = new Scanner(System.in);
				System.out.println("중간:");
				int mid = sc.nextInt();

				System.out.println("기말:");
				int fin = sc.nextInt();
				
				int a = (mid + fin) / 2;
				
				int all = (mid + fin) ;
				String grade = "F";
				
				if (a >= 90) {
					grade = "A";
				} else if (a >= 80) {
					grade = "B";
				} else if (a >= 70) {
					grade = "C";
				} else if (a >= 60) {
					grade = "D";
				}
		
				System.out.println("평점 :" + all);
				System.out.println("평균:" + a);
				System.out.println("등급:" + grade);
		
				
				//20 이상 → "성인"
				//20 미만 → "미성년자"
				int age = 20;
				
				/*if (age >= 20) {
					System.out.println("성인");
				}if (age < 20) {
					System.out.println("미성년자");
				}*/

				if (age >= 20) {
					System.out.println("성인");
				} else {
System.out.println("미성년자");
				}
				
				
				
				
				
				
}
}
