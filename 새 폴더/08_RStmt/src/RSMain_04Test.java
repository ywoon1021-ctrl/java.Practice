import java.util.Random;
import java.util.Scanner;

public class RSMain_04Test {
	public static void main(String[] args) {
		// 내가 입력한것이 컴터 숫자랑 일치할때까지 반복 (맞추면 끝)
		Scanner sc = new Scanner(System.in);
		Random r = new Random();
		
		while (true) {
		
		int com_num = r.nextInt(4)+1; //1234
		System.out.println(com_num);
		
		
		System.out.println("숫자를 입력 하시오(1~4)");
		int user_num = sc.nextInt();
		
		
		if (com_num == user_num) {
			System.out.println("정답!");
			break;
		}
			
		}
		// number 게임 up & down
		// oddeven 홀짝
		
		
	}
}
