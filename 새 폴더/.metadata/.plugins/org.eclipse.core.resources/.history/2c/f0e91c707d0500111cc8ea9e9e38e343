import java.awt.Frame;
import java.util.Scanner;

public class IMain03 {
	public static void main(String[] args) {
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
			
			Coffee coffee =null;
			// 다형성 - 하위타입을 상위 타입에 담음으로써 구현이 가능하다.
			if (num == 1) {
				 coffee = new Espresso();
				
			} else if (num == 2) {
				 coffee = new Cafe_latte();

			} else if (num == 3) {
				 coffee = new Vanilla_latte();

			} else if (num == 4) {
				 coffee = new Frappuccino();

			} else if (num == 5) {
				System.out.println("나가");
				break;
			}
			
			
			coffee.name();
			coffee.price();
			coffee.hot_or_ice();
		}
		
		

	}
}
