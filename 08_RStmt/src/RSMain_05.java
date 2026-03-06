import java.util.Scanner;

public class RSMain_05 {
	public static void main(String[] args) {
		// break : 현재 위치에서 가장 가까운 switch 또는 반복문 탈출
		// cotinue : 현재 반복을 건너 뛰고 증감식으로 넘어감 (다음 반복 진행)
		for (int i = 0; i < 10; i++) {
			if (i % 2 == 0) { // 증감식 ++로 이동
				continue;
			}
			System.out.println(i);
		}

		Scanner sc = new Scanner(System.in);

		aaa: for (int i = 0; i < 3; i++) {// 3번 반복
			// 레이블 (반복문이 중첩 됬는데 switch 랑 같이 쓰는경우 유용)
			bbb: while (true) { //lable부여 
				System.out.println("정답은?: ");
				int ans = sc.nextInt();

				switch (ans) {
				case 1:
					System.out.println("정답!");
					break;
				case 2:
					System.out.println("땡!");
					break;
				case 3:
					System.out.println("종료");
				//	break bbb; // switch 탈출
					break aaa; // for문 탈출

				default:
					break;
				}
			}
//	if (ans == 3) {
//		break;
//	}	
		}
	}
}
