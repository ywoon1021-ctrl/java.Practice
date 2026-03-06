
public class Applegoods {

	//private 
	String name;
	// 캡슐화
	
	private int price; // 인스턴스 변수 => 인스턴스를 만들어야 쓸수 있으니까
	// private 같은 클래스 안에서만 접근 가능
	static int cnt; // 클래스 변수 heap이아닌 static 메모리에 넣는다

	// static final = 상수(변수의 반대 고정값)
	// 상수는 대문자로 = 안하면 욕먹음 (약속)
	static final String MAKER = "apple";

	
	public void set_price(int price) {
		if (price > 2000) {
			price = 1900;
		} // 메서드 안에서 제한주기
		this.price = price;
	}

	// 가격만 구해주는 (돌려주는, return 해주는)
	public int getprice() {
		return price;
	}

	public Applegoods() {
		cnt++;
		// TODO Auto-generated constructor stub
	}

	public Applegoods(String name, int price) {
		super();
		this.name = name;
		this.price = price;
		cnt++;
	}

	void info() {
		System.out.println(name);
		System.out.println(price);
		System.out.println(MAKER);

	}

}
