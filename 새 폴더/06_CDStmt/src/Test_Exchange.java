import java.util.Scanner;

public class Test_Exchange {
	public static void main(String[] args) {

		// 거스름돈 계산기

		// 이렇게 입력 했을때
		// 137,894

		// 5만원권 :2장
		// 만원권 : 3장
		// 5000원권 : 1장
		// 1000원권 : 2장
		// 500원 : 1개
		// 100원 : 3개
		// 50원 : 1개
		// 10원 : 4개
		
		
		
		
		
		
		
		
		// 잔돈 불가 금액 : 4원.
		// 유저 입력 받을 준비
		Scanner sc = new Scanner(System.in);
		System.out.println("계산 금액?"); // 137,894

		int money = sc.nextInt();

		if (money >= 50000) {
			int fw = money / 50000;
			System.out.printf("5만원: %d장\n", fw);
			// money -= 50000 * fw;

			money %= 50000;
		}
		if (money >= 10000) {
			int ow = money / 10000;
			System.out.printf("1만원: %d장\n", ow);

			money %= 10000;
		}

		if (money >= 5000) {
			int ow = money / 5000;
			System.out.printf("5천원: %d장\n", ow);

			money %= 5000;
		}
		if (money >= 1000) {
			int ow = money / 1000;
			System.out.printf("천원: %d장\n", ow);

			money %= 1000;
		}
		if (money >= 500) {
			int ow = money / 500;
			System.out.printf("500: %d개\n", ow);

			money %= 500;
		}
		if (money >= 100) {
			int ow = money / 100;
			System.out.printf("100: %d개\n", ow);

			money %= 100;
		}
		if (money >= 50) {
			int ow = money / 50;
			System.out.printf("50: %d개\n", ow);

			money %= 50;
		}
		if (money >= 10) {
			int ow = money / 10;
			System.out.printf("10: %d개\n", ow);

			money %= 10;
		}
		if (money < 10) {

			System.out.println("잔돈 불가 금액:" + money);
		}

	}
}
