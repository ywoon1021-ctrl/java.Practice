import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class CMain04 {
	public static void main(String[] args) {

		// List 계열 -ArrayList : 가변 배열
		// Set 계열 - Hashset : 가변 배열 , 중복 자동 제거, 순서 랜덤

		HashSet<Integer> hs = new HashSet<Integer>();
		hs.add(10);
		hs.add(20);
		hs.add(30);
		hs.add(10);
		hs.add(20);
		hs.add(30);
		hs.add(10);
		hs.add(20);
		hs.add(30);

		System.out.println(hs.size());
		// 중복 자동 제거

		for (Integer i : hs) {
			System.out.println(i);
		} // 순서 랜덤

		// hashset -> arraylist

		List<Integer> list = new ArrayList<Integer>(hs);
		System.out.println(list.get(0));
		System.out.println("---------------");

		Collections.shuffle(list);
		for (Integer ii : list) {
			System.out.println(ii);
		}

		System.out.println("-----------");

		Set<Student> students = new HashSet<Student>();

		Student s1 = new Student("ky", 10, 15, 18, 58);
		System.out.println(s1);
		students.add(s1);
		students.add(new Student("kg", 20, 57, 89, 45));
		students.add(new Student("kd", 15, 45, 45, 38));
		students.add(new Student("ks", 12, 80, 78, 47));
		students.add(new Student("ka", 51, 85, 89, 99));

		System.out.println(students.size());

		Student ss = new Student("ky", 10, 15, 18, 58);
		students.add(ss);
		students.add(ss);
		students.add(ss);
		students.add(ss);

		System.out.println(students.size());

		System.out.println("------------");

		Random r = new Random();
		Set<Integer> lotto = new HashSet<Integer>();

		while (true) {
			lotto.add(r.nextInt(45) + 1);
			if (lotto.size() == 6) {
				break;
			}
		}
		for (Integer i : lotto) {
			System.out.print(" " + i + " ");
		}

	}
}