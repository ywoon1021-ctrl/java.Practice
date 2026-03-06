
public class OMain01 {

	public static void main(String[] args) {
		// 객체지향 - 실생활 반영

		// 객체 - 존재하는 모든것

		// dog
		// 나이 3살
		// 이름이 초코
		// 체중이 3.5kg

		// 실제 강아지 생성.
		Dog dog1 = new Dog();
		System.out.println(dog1);

		dog1.name = "초코";
		dog1.age = 3;
		dog1.weight = 3.5;
		dog1.printInfo();

		// dog2
		// 나이가 5살, 이름이 요키, 체중이 4

		Dog dog2 = new Dog(); // 실체화, 인스턴스, 객체생성
		dog2.age = 5;
		dog2.name = "요키";
		dog2.weight = 4;
		dog2.printInfo();

		dog1.bark();
		dog2.bark();

		System.out.println("------------");

		// 컴퓨터를 객체로
		// cpu 2.5, ram 8, ssd 256
		// 제품정보 출력해주는 기능

		// 컴 -> 객체? : class

		// 객체화, 인스턴스화, 실체화 => new로 만들라는말

		Computer com1 = new Computer();
		com1.cpu = 2.5;
		com1.ram = 8;
		com1.ssd = 256;
		com1.info();
		
		// Test
		
		// 아메리카노 2000원
			// 만들고 정보 출력
		Coffee americano = new Coffee();
		americano.price = 2000;
		
		
		//카페라떼 2500원
		// 만들고 정보 출력

	}
}
