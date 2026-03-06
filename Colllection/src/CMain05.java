import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class CMain05 {
	public static void main(String[] args) {

		// Map 계열 - hash MAp : 가변 사이즈, 순서 시스템 x 키-값쌍 
		Map<String, Integer> m = new HashMap<String, Integer>();
		
		m.put("국밥", 500);
		m.put("짬뽕", 700);
		m.put("순두부찌개", 600);
		
		System.out.println(m.get("국밥"));
		
		// 찾고싶은 학생.
		
		// 찾을 학생의 이름을 입력하면 그 학생의 정보를 출력
		
		// 학생을 번호로 찾겠다 => List
		// 학생을 이름으로 찾겠다 => map 순서 개념이 없다
		
		Map<String, Student> student = new HashMap<String, Student>();
		student.put("영운", new Student("yw",100,100,100,10));
		student.put("동윤", new Student("dy",20,10,100,100));
		student.put("동민", new Student("dm",10,10,10,10));
		student.put("동헌", new Student("dh",20,101,010,10));
		
		System.out.println(student.get("동윤").getAge());
		Scanner sc = new Scanner(System.in);
		System.out.println("----------");

		Set<String> names =	student.keySet();
		
		
			System.out.println(names);
		
		
		System.out.println("----------");
		
		System.out.println("누구?(이름): ");
		String name = sc.next();
	
		System.out.println(student.get(name));
	}
}
