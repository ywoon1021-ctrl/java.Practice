import java.util.Random;
import java.util.Scanner;

public class Test_0E {
	public static void main(String[] args) {
		// 홀짝게임

		// 입력
		Scanner sc = new Scanner(System.in);

		// 랜덤 숫자 뽑을 준비
		Random r = new Random();
		int com = r.nextInt(1,10); // 0,1,2 3개
		com++;
		System.out.println(com);
		// 사용자 숫자 입력창

		System.out.println("1.홀	 2.짝");

		// 판정
		// 맞히면 "정답"
		// 틀리면 "땡"
		int a = sc.nextInt();
		if (com % 2 == a % 2) {
			System.out.println("정답");
		} else {
			System.out.println("땡");
		}
		
		//
		//
		// 결과
		
		
		
		
		
	}
}
