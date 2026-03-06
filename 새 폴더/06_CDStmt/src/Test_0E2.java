import java.util.Random;
import java.util.Scanner;

public class Test_0E2 {
	public static void main(String[] args) {
		// 홀짝게임
		// 입력
		// 랜덤 숫자 뽑을 준비
		// 사용자 숫자 입력창
		// 판정
		// 맞히면 "정답"
		// 틀리면 "땡"
		// 결과
		Scanner sc = new Scanner(System.in);

		Random r = new Random();
		
			
		while (true) {
		
		int com = r.nextInt(1,10); // 0,1,2 3개
		com++;
		System.out.println(com);

		System.out.println("1.홀	 2.짝	3. 종료");
		int a = sc.nextInt();
		
		// 종료 && 예외 처리
		if (a ==3 ) {
			System.out.println("종료합니다.");
		break;
		}else if (a != 1&& a!=2) {
		//}else if (a <1|| a >3) {
			
			System.err.println("입력 오류");
			continue;
			
		}
			
		if (com % 2 == a % 2) {
			System.out.println("정답");
		} else {
			System.out.println("땡");
		} 
		}
		
		
		
		
		
		
	}
}
