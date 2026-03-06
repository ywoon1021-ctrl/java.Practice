import java.util.Scanner;

public class EHmain {
	public static void main(String[] args) {

		/*
		 * 
		 * 에러(ERROR) : 자바 문법 안맞는거. 컴파일 못함. 프로그램 완성 안됨.
		 * 
		 * 경고(Warning) : 뒷정리 덜했거나, 사용하지 않는 자원.. 프로그램 동작 정상
		 * 
		 * 예외(Exception) : 프로그램 정상 동작. 예기치 않은 상황이 발생해서 실행 안되는거 예외처리. 우리의잘못x, 대비는 해야됨.
		 */

		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("x : ");
			int x = sc.nextInt();
			System.out.println("y : ");
			int y = sc.nextInt();
			System.out.println(x/y);
			// 문제 발생이 예상 되는 코드
			
		} catch (Exception e) {
			System.out.println("알수 없는 이유로 문제가 발생하였습니다.");
			e.printStackTrace(); // 개발자 확인용
		}

	}

}
