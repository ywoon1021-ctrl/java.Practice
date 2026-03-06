//Student is a human => 상속(extends) 가능
public class Student extends Human {
	int en_score;

	// 오버로딩 : 메서드이름이 같은데 파라미터의 갯수 또는 타입이 다른것
	// 오버 라이딩	: 상위 클래스에서 상속 받은 메서드의 재정의
	
	@Override
	void info() {
		super.info();
		// super => superclass
		System.out.println(en_score);

	}

}
