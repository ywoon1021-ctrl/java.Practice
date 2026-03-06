// 다형성 적용 x
import java.awt.Frame;
import java.util.Scanner;

public class IMain02 {
	public static void main(String[] args) {

		// 콘솔 안내
		// 주문하시겠어요??

		// 1. 에스프레소 2. 카페라떼 3. 바닐라라떼 4. 프라푸치노
		// 5. 돈이 모자라요.. -> 그럼 나가 (break;)
		// 그 외 번호 입력시 -> 메뉴에 없네요

		// 2,3 선택시 -> hot or iced 까지 물어보기
		// 나머지 메뉴 선택시 메뉴명,가격만 출력해주기.

		// sca, wh, if, 예외처리
		Scanner sc = new Scanner(System.in);

		int num = 0;
		while (true) {

			System.out.println("주문해주세요");
			System.out.println("1. 에스프레소 2.카페라떼 3.바닐라라떼 4. 프라프치노 5. 돈이 모자라요..");
			num = sc.nextInt();

			if (num < 1 || num > 5) {
				System.err.println(" 없는 메뉴");
				continue;
			}

			if (num == 1) {

				Espresso espresso = new Espresso();
				espresso.name();
				espresso.price();
				
			} else if (num == 2) {
				Cafe_latte cafe_latte = new Cafe_latte();
				cafe_latte.name();
				cafe_latte.price();
				cafe_latte.hot_or_ice();

			} else if (num == 3) {
				Vanilla_latte vanilla_latte = new Vanilla_latte();
				vanilla_latte.name();
				vanilla_latte.price();
				vanilla_latte.hot_or_ice();

			} else if (num == 4) {
				Frappuccino frappuccino = new Frappuccino();
				frappuccino.name();
				frappuccino.price();

			} else if (num == 5) {
				System.out.println("나가");
				break;
			}
			
		}

	}
}
