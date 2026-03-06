
public class HAMain {
	public static void main(String[] args) {

		// 사람
		// 이름, 나이, 성별, 자기소개 기능
		Person person = new Person("ky", 28, "남", null);
		person.info();

		System.out.println("--------------------");

		// 강아지
		// 이름, 나이, 종, 정보 출력
		Dog dog = new Dog("coco", 5, "시고르자브종");
		dog.info();

		person.setPet(dog);
		person.info();// => 주소값
		
		System.out.println("--------");
		Person person2 = new Person("ll", 52, "여", new Dog("coco", 5, "시고르자브종"));
		person2.info();
	}
}
