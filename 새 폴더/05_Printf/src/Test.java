import java.util.Scanner;

import javax.print.DocFlavor.STRING;

public class Test {
	public static void main(String[] args) {

		// 숫자 4개를 하나씩 입력 받기
		// ex)

		// 입력 1 : 사용자가 숫자 하나를 입력
		// 입력 2 : 사용자가 숫자 하나를 입력
		// 입력 3 : 사용자가 숫자 하나를 입력
		// 입력 4 : 사용자가 숫자 하나를 입력

		// 결과 출력
		// 5 + 2 + 6 + 14 = 27
		// 총합 : 27

		Scanner key = new Scanner(System.in);
		/*
		 * System.out.print("입력 1 :"); int a = key.nextInt();
		 * System.out.print("입력 2 :"); int b = key.nextInt();
		 * System.out.print("입력 3 :"); int c = key.nextInt();
		 * System.out.print("입력 4 :"); int d = key.nextInt();
		 * 
		 * int max = a + b + c + d; System.out.printf("결과출력\n%d + %d + %d + %d = %d", a,
		 * b, c, d, max); System.out.printf("\n총합 : %d", max);
		 */

		// test2
		// 동물원의 동물 리스트를 뽑자
		// ex)동물 : 개체수

		/*
		 * System.out.print("동물종류는? :"); String a = key.next();
		 * System.out.print("마리수는? :"); int a1 = key.nextInt();
		 * System.out.print("동물종류는? :"); String b = key.next();
		 * System.out.print("마리수는? :"); int b1 = key.nextInt();
		 * System.out.print("동물종류는? :"); String c = key.next();
		 * System.out.print("마리수는? :"); int c1 = key.nextInt();
		 * System.out.print("동물종류는? :"); String d = key.next();
		 * System.out.print("마리수는? :"); int d1 = key.nextInt();
		 * 
		 * 
		 * System.out.printf( "OO 동물원 동물현황\n%s: %d\n%s: %d\n%s: %d\n%s: %d\n"
		 * ,a,a1,b,b1,c,c1,d,d1);
		 * 
		 * //test 3 // 물건을 살때 금액이 10000원 이상일때 10%할인 2만원이상 20%할인 // 물건 금액 // 적용 할인율 //
		 * 할인된 금액 // 최종 가격
		 * 
		 * /*int price, sale, discount, final_price; price = 20000; sale = price >=
		 * 20000 ? 20 : 10; sale = price < 10000 ? 0 : sale;
		 * System.out.println("물건금액 : "+price);
		 * System.err.println("적용된 할인율 : "+sale+"%"); discount = (int)
		 * (price*(sale/100.0)); System.out.println("할인금액 : "+discount); final_price =
		 * price-discount; System.out.println("최종금액 : "+final_price);
		 */

		// test 3
		// 물건을 살때 금액이 10000원 이상일때 10%할인 2만원이상 20%할인
		// 물건 금액
		// 적용 할인율
		// 할인된 금액
		// 최종 가격

		/*
		 * int price = 21000; int sale = price >= 20000 ? 20 : 10; sale = price < 10000
		 * ? 0 : sale; System.out.println("물건 금액 :" + price);
		 * System.out.println("적용할인률 :" + sale + "%"); int discount =
		 * (int)(price*(sale/100.0)); //9000 // 17000 - 10%=(17000/10) // 17000 - 1700=
		 * 15300 System.out.println("할인금액 :" + discount); int all = price - discount;
		 * System.out.println("최종금액 :" + all);
		 */

		// test 4
		// 주문번호: 012
		// 상품명: 키보드
		// 가격: 1234.57원
		// printf만 사용
		// 소수점 둘째 자리까지
		int orderNo = 12;
		double price = 1234.567;
		String product = "키보드";
		System.out.printf("주문번호: %03d", orderNo);
		System.out.printf("\n상품명: " + "%s" , product );
		System.out.printf("\n가격: " + "%.2f" , price  );
		
		// %d : 정수형 변수 값 들어올 자리 - %03d : 3자리수 출력 ex) 001
		// %f : 실수형 변수 값 들어올 자리 - %.2f : 소수점 2자리 출력 ex) 1.23
		// %s : String 변수 값 들어올 자리

	}
}
