
public class Oper02 {
	public static void main(String[] args) {

		// 논리 (비교) 연산자 : 결과로 boolean 타입으로 나옴 (t/f)
		// >(초과), <,(미만), >=(이상), <=(이하) == (같다) !=(다르다)

		int x = 10;
		int y = 20;

		boolean a = x != y;
		System.out.println(a);

		// 결합 연산자 : 논리 연산자 여러개 묶는 것

		// && (and) : 그리고 둘다 맞으면 true
		// || (or) : 그러거나 a 나 b 를 만족하면 true
		// ^ (xor) : a ^ b => a 나 b 하나만 만족하면 true

		// x가 5보다 크고 y가 10 보다 작나?
		boolean c = x > 5 && y < 10;

		// x가 5보다 크거나 y가 10 보다 작나?
		boolean d = x > 5 || y < 10;

		//
		boolean e = x > 5 ^ y < 10;

		System.out.println(c);

		// 단항 연산자
		// ! (not) : !A => A의 결과를 반대로

		// 놀이 동산

		// 놀이기구 타도 되는지 체크 하는 프로그램.

		// 키, 나이

		/*
		 * boolean ok = age >= 10 && height > 200; System.out.println(ok);
		 * 
		 * // 확률이 낮은 것을 앞으로 배치 하면 연산 횟수가 줄어든다. boolean ok1 = height > 200 && age >= 10;
		 * System.out.println(ok1 + "~");
		 * 
		 * 
		 * boolean ok2 = age >= 10 || height > 200; System.out.println(ok2);
		 * 
		 * 
		 * height = 220; // 키가 200이 넘으면 타면 안됨 boolean ok5 = height > 200;
		 * System.out.println(!ok5);
		 * 
		 * height = 230; // 키가 200이 넘으면 타면 안됨 boolean ok6 = !(height > 200);
		 * System.out.println(ok6);
		 * 
		 * // 삼항 연산자 (참/거짓 개념) // 둘중하나
		 * 
		 * // 조건식 ? true : false값
		 * 
		 * // 나이가 8살이 넘으면 welcome 안넘으면 go home String ms = age > 8 ? "welcom"
		 * :"go home"; System.out.println(ms);
		 * 
		 * // 홀, 짝 System.out.println(age % 2 == 1); // 홀 System.out.println(age % 2 ==
		 * 0); //짝
		 */

// Test
		// 입장료
		// 키 200넘거나 나이가 20 이상이면 10000원 , 아니면 5000원

		// 할인
		// 나이가 짝수면 1000원, 아니면 500원 할인
		// 총요금
		// 입장료 - 할인

		// 결과 출력

		// 입장료 : 00원
		// 할인 : 00원
		// 총요금 : 00원

		int height = 180;
		int age = 17;

		int cost = height > 200 || age > 20 ? 10000 : 5000;
		int discount = (age % 2 == 0) ? 1000 : 500;
		int all = cost - discount;
		System.out.println("입장료 : " + cost + "원");
		System.out.println("할인 : " + discount + "원");
		System.out.println("총요금 : " + all + "원");
		
		// String ms = age > 8 ? "welcom" :"go home";
		// System.out.println(age % 2 == 1); // 홀
		// System.out.println(age % 2 == 0); //짝 
		//	boolean	discount = age % 2==01;// 홀
		//	System.out.println("입장료:"+ cost );
		//	System.out.println("할인:"+ discount );
		//	System.out.println("총요금:"+ cost - discount );

		
		//test2
		// 내가 남자일때 t 여자면 f
		String gender = "남자";
		boolean sex = gender == "여자"; 
		System.out.println(sex);
		
		//test3
		// 남자이거나 키가 180이 이상이거나 일때 할인 5000원 아니면 3000원
		
		int dis = gender == "남자" || height >=180 ? 5000 : 3000;
		System.out.println(dis);
		
		// test 4
		// 남자의 키가 180이 아니거나 나이가 홀수일때만 통과
		
		String pass = height != 180 || age % 2==1 ? "true" : "false" ;
		System.out.println(pass);
				//(height != 180)
		
		// test 5
		// ms 에서 만든 년도가 짝수 년도이면 당근 아니면 오이
		String makername = "ms";
		int number = 2001;
		
		String ca = number % 2==0 && makername == "ms" ? "당근" : "오이";
		System.out.println(ca);
		
		
		
		
	}

}
