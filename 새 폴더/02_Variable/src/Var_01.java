
public class Var_01 {
	public static void main(String[] args) {

		// 변수: 임시 데이터 저장

		// 데이터를 담는 그릇 (변수)
		// 내용물의 데이터 타입 (형 type)

		// 데이터 타입에 엄격하다 (밥그릇에 물 못 넣음)

		// 데이터는 수정이 가능 하다 (같은 밥그릇에 다시 밥을 넣을 수 있다.)
		// 변수 만들기
		// 자료형 (그릇) 변수명 (그릇 이름)

		int a = 0;
		System.out.println("0");
		System.out.println(0);
		System.out.println(a);
		// 변수 문자는 " " 포함x 상기 a와 하기 a는 같다

		// 내 나이를 저장 30
		int myAge; // myAge 라는 그릇을 생성.
		myAge = 30; // 거기에 20을 담음

		System.out.println(myAge);
		System.out.println("myAge");
		System.out.println(30);

		// 내 신발사이즈를 저장 (265)
		int shosesize; // 변수선언
		shosesize = 265; // 변수선언
		System.out.println(shosesize);

		int shosesize2 = 265; // 선언및 초기화

		System.out.println(shosesize2);

		shosesize2 = 100;

		System.out.println(shosesize2);

		int the_nuber_of_hair = 10000;
		int theNuberOfHair = 10000; // camel case(취향임)

		System.err.println(the_nuber_of_hair);
		// 변수 이름 잘
		// 변수명 (알아보기 쉽게)

		/*
		 * 자유롭되 몇가지 규칙/제한 있음 : 자바문법x, 숫자로시작x, 소문자 시작o => 약속, 띄어쓰기 대신 낙타체 또는
		 * 
		 * 특수문자는 만($도 가능) => 자바문법 꼭 써야되면 앞에 _
		 * 
		 * 
		 */

		// test
		// 가격 100$

		int price = 1000;

		System.out.print("핸드폰가격 : ");
		System.out.print(price);
		System.out.println("$");

		System.out.println("핸드폰가격 : " + price + "$");
		
		
		// System.out.printf("%d$", price);

		
		
	}
}
