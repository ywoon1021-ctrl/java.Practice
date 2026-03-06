import java.util.Random;
import java.util.Scanner;

public class RSPMain {
	public static void main(String[] args) {

		// 가위,바위,보
		// 컴 유저
		// ui
		System.out.println("---------");
		System.out.println("1. 가위");
		System.out.println("2. 바위");
		System.out.println("3. 보");
		System.out.println("4. 종료");
		System.out.println("---------");
		System.out.println("뭐?");
		// 컴터가 숫자 유저 입력

		Scanner sc = new Scanner(System.in);
		Random r = new Random();
		// 변수 선언
		int com = 0;
		int user = 0;
		int result = 0;
		int totalwin = 0; // (승)
		int combo = 0; // (연승)
		int max = 0; // (최다횟수)
		double winrate = 0; // (승률)
		int turn = 0;
		int draw = 0;
		String gababo[] = { "0", "가위", "바위", "보" };
		// 0~2
		while (true) {

			if (max < com) {
				max = com;
			}

			com = r.nextInt(3) + 1;
			user = sc.nextInt();
			if (user >=5 || user < 1) {
				System.err.println("입력 오류");
				continue;
			}
			turn++;
			if (user == 4) {
				System.out.println("종료");
				System.out.println("총이긴횟수:" + totalwin);
				System.out.println("최다연승:" + max);
				break;
			}
			result = user - com;

			System.out.println("user: " + gababo[user]);
			System.out.println("com: " + gababo[com]);

			if (com == user) {
				System.out.println("무승부");
				combo = 0;
				draw++;
			} else if (result == -2 || result == 1) {
				// 0 무승부
				// -2,1
				// win
				combo++;
				totalwin++;
				System.out.println("승");
				System.out.printf("%d 회 연승중", combo);
			} else {
				System.out.println("패");
				combo = 0;
			}
			winrate = (double) totalwin / turn -draw * 100;
			System.out.printf("현재 나의 승률 :%.1f%%\n ", winrate);
			//%문자 넣고 싶을때 %%
			/*
			 * if (user == com) { System.out.println("비겼습니다.");
			 * 
			 * 
			 * // 1 가위 - 바위 1 - 2 // 2 바위 - 보 2 - 3 // 3 보 - 가위 3 - 1 } else if ((user == 2
			 * && com == 1) ||(user == 3 && com == 2) ||(user == 1 && com == 3)) {
			 * System.out.println("이겼습니다.");
			 * 
			 * } else if ((user == 1 && com == 2) ||(user == 2 && com == 3) ||(user == 3 &&
			 * com == 1)){ System.out.println("졌습니다."); }
			 */

		}

	}

	// 게임은 반복되어야 함
	// 예외 처리가 필요

	// 몇번 이겼는지? - 종료 할때 총 이긴 횟수를 입력
	// @연승
	// @ 최다 연승 횟수 안내
	// (연승과 최다연승은 다름. 2번 이겼다가 지면 연승은 깨지는거고
	// 4번 연승한적이 있다가 지고 2번 연승하고 게임을 종료하면 최다 연승은 4)
	// @ 현재 나의 승률 = 이긴거 / 전체 게임수 * 100
	// 비겼을때 카운트 할지

}
