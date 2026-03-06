import java.util.Random;
import java.util.Scanner;

public class RSP_02 {
public static void main(String[] args) {
	/* 기본 기능 요구사항

	사용자는 숫자 입력으로 가위·바위·보를 선택한다

	1 : 가위
	2 : 바위
	3 : 보
	4 : 게임 종료

	// 게임은 반복되어야 함
	// 예외 처리가 필요
	// 몇번 이겼는지? - 종료 할때 총 이긴 횟수를 입력
	// @연승
	// @ 최다 연승 횟수 안내
	// (연승과 최다연승은 다름. 2번 이겼다가 지면 연승은 깨지는거고
	// 4번 연승한적이 있다가 지고 2번 연승하고 게임을 종료하면 최다 연승은 4)
	// @ 현재 나의 승률 = 이긴거 / 전체 게임수 * 100
	// 비겼을때 카운트 할지*/
	Scanner sc = new Scanner(System.in);
	Random r = new Random();
	//UI
	System.out.println("---------");
	System.out.println("1. 가위");
	System.out.println("2. 바위");
	System.out.println("3. 보");
	System.out.println("4. 종료");
	System.out.println("---------");
	System.out.println("뭐?");
	
	// 변수 선언
	int com = 0;
	int user = 0;
 	String gababo[] = {" ","가위","바위", "보"};
	while (true) {
		
	
		com= r.nextInt(3)+1; // 배열이 0부터 시작 하기때문에 +1(빈칸""날림)
		user = sc.nextInt();
		
		System.out.println("com: "+ gababo[com]);
									//234
		System.out.println("유저:"+ gababo[user]);
									//123 => 4부터는 배열 길이부족()
		

		if (user == com) {
			System.out.println("비겼습니다.");
		}else if (user - com == -2 || user - com == 1) {
			System.out.println("승리 하였습니다.");
			//가위바위보 게임 승리 조건
			//u=c(비김) u 승리
			//가위	보	1	3
			//바위	가위	2	1
			//보	 	바위	3	2
			// => (1-3=-2, 2-1=1, 3-2=1)=> user - com == -2 || user - com == 1
		}else {
			System.out.println("패배했습니다.");
		}
	}

}
}
