import java.util.Random;
import java.util.Scanner;

public class ccc {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Random r = new Random();
		// 
		String[] facetag = {"", "왼쪽", "오른쪽" , "위", "아래", "가만히"};
		
		// 먼저 선언
		int cnt = 0;  
		int comfacce, myface =0;
		
		while (true) {
			comfacce = r.nextInt(5) + 1;

			System.out.println(comfacce);

			System.out.println("---------");
			System.out.println("1. 왼쪽");
			System.out.println("2. 오른쪽");
			System.out.println("3. 위");
			System.out.println("4. 아래");
			System.out.println("5. 가만히");
			System.out.println("---------");
			System.out.println("어디 ?? (숫자로 입력)");

			 myface = sc.nextInt();
			
			 if (myface<1||myface>5) {
				System.err.println("입력 오류");
				continue; 
			}
			 
			 System.out.println("나: "+ facetag[myface]);
			 System.out.println("컴: "+ facetag[comfacce]);
			 
			 
			 // 판단
			if (comfacce == myface) {
				System.out.println("걸림");
				System.out.println(cnt+"번 버팀");
				break;
			} else {
				System.out.println("피함");
				cnt++;
			}
		}
		// 결과 출력
		// 나 : 왼쪽
		// 컴 : 위
		// 피함

		// 예외 처리(입력 오류)
		// 피하면 여러번 피할수 있게
		// 걸리면 끝
		// @ 몇번 버텼는지(걸리면 몇번 버텼는지 안내)

	}
}
