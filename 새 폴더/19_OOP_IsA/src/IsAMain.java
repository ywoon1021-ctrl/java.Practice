// 자동차 is a  사이버 트럭
// 슈퍼 클래스(상위, 부모클래스) is a 서브 클래스


public class IsAMain {
	public static void main(String[] args) {
		
		
		// 사람 = 이름, 나이			자기소개 (tostring)
		Human human = new Human();
		human.name = "somebody";
		human.age = 10;
		human.info();
		System.out.println("----");
		
		
		// 학생 = 이름, 나이, 영어점수		자기소개기능
		Student student =new Student();
		student.name ="ky";
		student.age =20;
		student.en_score = 90;
		student.info();
		
		
		// 선생 = 이름, 나이, 과목		자기소개기능
		Teacher teacher = new Teacher();
		teacher.name = "mm";
		teacher.age = 33;
		teacher.subject = "eng";
		teacher.info();
		
	}
}
