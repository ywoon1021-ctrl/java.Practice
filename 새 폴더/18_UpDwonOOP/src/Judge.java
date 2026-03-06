
public class Judge {

	public void play(Player player, Enemy enemy) {
		int com_num = enemy.choose_n();
		System.out.println(com_num);
// 개발자 확인용

		for (int turn = 1; turn < 11; turn++) {
			if (turn == 10) {				
			}
			
			System.out.printf("현재 %d번째 도전중\n",turn);
			System.out.println("뭐 (1~100)");
			int play_num = player.say();

			if (play_num < 1 || play_num > 100) {
				System.err.println("입력 오류");
				turn--;
				continue;
			} else if (turn == 11) {
				System.out.println("게임끝.");
				break;
			}

			boolean is_over = result(com_num, play_num,turn);
			if (is_over) {
				break;
			}
		}

	}

	private boolean result(int com_num, int play_num, int turn) {

		if (com_num == play_num) {
			System.out.println("정답");
			return true;
		} else if (com_num < play_num) {
			System.out.println("다운");
		}else if (turn == 10) {
			System.out.println("게임끝");
		}
		else {
			System.out.println("업");
		}
		return false;

	}
}