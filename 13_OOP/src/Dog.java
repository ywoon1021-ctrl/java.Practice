
public class Dog {
// 속성 -이름, 나이, 체중

	String name;
	int age;
	double weight;

	// 정보 출력하는 기능 
	public void printInfo() {
		System.out.println("강아지 이름 : " + name);
		System.out.println("강아지 나이 : " + age);
		System.out.println("강아지 체중 : " + weight + "kg");

	}

	// 짖는기능
	
	public void bark () {
		System.out.println(name + ": 멍!");
		
		
	}
	
	
	
	
}
