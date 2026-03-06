interface Coffee {
	public abstract void name();// 껍데기만 있는 메서드 _body {}가 없다 (추상 매서드).

	void price(); // abstract 생략 가능.
	// interface 는 강제, 규약성이 있다.

	default void hot_or_ice() {
		// default 메서드 body를 갖는 메서드
		// 원하는 곳에만 오버라이드 가능
	}
}

//implements 구현 extends 상속
class Espresso implements Coffee {

	@Override // 재정의
	public void name() {
		System.out.println("에스프레소");
	}

	@Override
	public void price() {
		System.out.println(3000 + "원");
	}

}

class Cafe_latte implements Coffee {

	@Override
	public void name() {
		System.out.println("카페 라떼");

	}

	@Override
	public void price() {
		System.out.println(5000 + "원");

	}

	@Override
	public void hot_or_ice() {
		// TODO Auto-generated method stub
		Coffee.super.hot_or_ice();
		System.out.println("hot_or_ice?");
	}
}

class Vanilla_latte implements Coffee {

	@Override
	public void name() {
		System.out.println("바닐라라 라떼");

	}

	@Override
	public void price() {
		System.out.println(6000 + "원");

	}

	@Override
	public void hot_or_ice() {
		// TODO Auto-generated method stub
		Coffee.super.hot_or_ice();
		System.out.println("hot_or_ice?");

	}

}

class Frappuccino implements Coffee {

	@Override
	public void name() {
		System.out.println("프라프치노");

	}

	@Override
	public void price() {
		System.out.println(7000 + "원");

	}

}
// 인터페이스 -> 매게체.(페이스 사이에)

public class IMain {
	public static void main(String[] args) {
		// 다향성 (polymorpysm)
		// 하나의 인터페이스를 통해서 다양한 형태의 결과로 나가는것.
		
		Coffee coffee = new Vanilla_latte();
		coffee.name();
		coffee = new Cafe_latte();
		coffee.name();
		
		
		// 커피
		Espresso espresso = new Espresso();
		espresso.name();
		espresso.price();

		Cafe_latte cafe_latte = new Cafe_latte();
		cafe_latte.name();
		cafe_latte.price();
		cafe_latte.hot_or_ice();

		Vanilla_latte vanilla_latte = new Vanilla_latte();
		vanilla_latte.name();
		vanilla_latte.price();
		vanilla_latte.hot_or_ice();
		
		Frappuccino frappuccino = new Frappuccino();
		frappuccino.name();
		frappuccino.price();

	}
}
