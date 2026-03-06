
public class Person {

	String name;
	int age;

	// 클래스 이름이랑 똑같이 생김 메서드
	// 기본값 초기화, 부팅 로고 같은 느낌으로 가시화 시킨것
	// 기본 생성자(생성자 전햐 안건드리면 지동 호출)
	// 안건드렸다는건 오버로딩 생성자를 만들지 않았다는뜻
	public Person() {
	//나중에 가면 등의 frame work등의도움으로 
	//객체 갱겅을 내가 직접하는게 아니라 대신해줌
		// 도움 받고 싶으면 있어야함 (다른애들이 기본 생성자 씀)
		// 그냥 만드셈
		System.out.println("사람등장");
		name = "unkonow";
		age = 1;//  초기값셋팅 용도도 가능		
	}

	// 오버로딩 생성자
	public Person(String name, int age) {
		super();
		this.name = name;
		this.age = age; // this =>이 클래스의 age
	}

	
	
	
	
	
}
