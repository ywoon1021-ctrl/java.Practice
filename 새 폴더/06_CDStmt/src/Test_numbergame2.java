import java.util.Random;
import java.util.Scanner;

public class Test_numbergame2 {

	public static void main(String[] args) {

		// up& down
		// 1. 입력, 랜덤 준비
		// 2. 컴터 숫자 뽑기 (0~99) 1~ 100
		// 3. 유저 입력
		// 4. 판정
		// 결과에 따라 '업' '다운' '정답'
		//
		Scanner sc = new Scanner(System.in);
		Random r = new Random();
		// 반복 -> 맞추면 끝
		// @ 몇번만에 맞췄는지 안내하기(맞추면 안내)
		// @ 횟수 제한 10번(남은 기회 ~~번)
		// @ 예외 처리 - ex) 1~100 입력 오류 (횟수 안까기)

		int com = r.nextInt(1, 100);

		int a = 0;
		while (true) {
			System.out.println("횟수가 " + (10 - a) + "회 남았습니다.");

			if (a == 10) {
				System.out.println("게임 끝");
			}

			System.out.println(com); // (100)+1;

			System.out.println("number_1~100:");
			int user = sc.nextInt();
			if (user < 1 || user > 101) {
				System.err.println("입력 오류");
				continue;
			}
			if (com > user) {
				System.out.println("업");
			}
			if (com < user) {
				System.out.println("다운");
			}
			if (com == user) {
				System.out.println("정답");

				System.out.println(a + 1 + "회 안에 맞췄습니다.");
				break;

			}
			a++;

		}
	}

}
