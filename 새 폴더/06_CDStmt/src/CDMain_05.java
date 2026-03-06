import java.util.Scanner;

public class CDMain_05 {
	public static void main(String[] args) {
		// if, eles <==> 삼항연산자
		// if <==> switch case

		String line = "geihan";
		switch (line) {
		case "야마노테선":
			System.out.println("1번 플렛폼");
			break;
		case "jr":
			System.out.println("2번 플렛폼");
			break;
		case "geihan":
			System.out.println("3번 플렛폼");
			break;

		default:
			break;
		}

		// 입력 받을 준비
		Scanner sc = new Scanner(System.in);

		System.out.println("---------------");
		System.out.println("몇번 메뉴? (1~4)");
		System.out.println(" 1. Americano ");
		System.out.println(" 2. Cafe latte");
		System.out.println(" 3. Vanilla latte");
		System.out.println(" 4. Moka latte");
		System.out.println("---------------");

		int number = sc.nextInt();

		// if, eles if
		// switch

		switch (number) {
		case 1:
			System.out.println("아메리카노 주문받았습니다.");
			break;
		case 2:
			System.out.println("카페라떼 주문받았습니다.");
			break;
		case 3:
			System.out.println("바닐라라떼 주문받았습니다.");
			break;
		case 4:
			System.out.println("모카라떼 주문받았습니다.");
			break;

		default:
			System.out.println("다시 주문하십시오");
			break;
		}

		if (number == 1) {
			System.out.println("아메리카노 주문받았습니다.");

		} else if (number == 2) {
			System.out.println("5");
		} else if (number == 3) {

		} else if (number == 4) {

		} else {

		}

		// 이병(1), 일병(2), 상병(3), 병장(4)

		// 이병 : 눈치, 부르면 튀어 나가기, 훈련, 잠
		// 일병 : 부르면 튀어 나가기, 훈련, 잠
		// 상병 : 훈련, 잠
		// 병장 : 잠

		String grade = "이병";

		switch (grade) {
		case "이병":
			System.out.println("눈치");
		case "일병":
			System.out.println("부르면 튀어 나가기");
		case "상병":
			System.out.println("훈련");
		case "병장":
			System.out.println("잠");
			break;

		default:
			System.out.println("사회인");
			break;
		}

		// 1~9살 업어주기
		// 20대 펍가기
		// 30대 일 열심히 하자
		int age = 5;
		switch (age) {
		case 1, 2, 3, 4, 5, 6, 7, 8, 9:
			System.out.println("업어주기");
			break;
		case 20, 21, 22, 23, 24, 25, 26, 27, 28, 29:
			System.out.println("펍가기");
			break;

		default:
			break;
		}

		
		
		
		
		
		
	}
}
