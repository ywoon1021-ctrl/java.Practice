
public class Programmer {

	String name;
	int age;
	boolean nightDuty;
	
	public Programmer() {
		// TODO Auto-generated constructor stub
	}// 생성자

	public Programmer(String name, int age, boolean nightDuty) {
		super();
		this.name = name;
		this.age = age;
		this.nightDuty = nightDuty;
	}// 오버로딩 생성자
	
	String work(String www) {
		if (www.equals("일")) {
			return "개발하기";
		}else if (www.equals("퇴근")) {
			return "ㄳㄳ";
		}
		
		return null;
	}
	
	void info() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(nightDuty);
	}
	
	
	
	
	
	
	
	
}
