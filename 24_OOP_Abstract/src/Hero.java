// 추상클래스 vs 인터페이스
// 공통점 : 인스턴스화 x
//abstract class 추상클래스

public abstract class Hero {
	// 추상 메서드를 갖는 클래스는 추상클래스여야 한다
	String name;

	// 강제성, 규격화
	abstract void attack();// {}body가 없다_ 껍데기만

	void fly() {
		System.out.println("날아가기");

	}// 일반 메서드

}




class Superman extends Hero {

	@Override
	void attack() {
		System.out.println("눈알 레이저");

	}

}

class Ironman extends Hero {

	@Override
	void attack() {
		System.out.println("펄스 레이저");
	}

}

class Hulk extends Hero {

	@Override
	void attack() {
		System.out.println("스메쉬");
	}

}
