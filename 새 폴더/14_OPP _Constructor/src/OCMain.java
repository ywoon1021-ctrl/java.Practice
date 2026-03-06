
public class OCMain {
	public static void main(String[] args) {
		// 사람
		// 이름 , 나이 속성
		Person person1 = new Person(); //=> 사람등장!

		person1.name = "영운";
		person1.age = 20;

		System.out.println(person1.name);
		System.out.println(person1.age);

		
		Person person2= new Person("지우",20);
		
		System.out.println(person2.name);
		System.out.println(person2.age);
		
	}
}
