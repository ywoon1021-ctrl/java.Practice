import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;


public class CMain02 {
	public static void main(String[] args) {
		// 가변 배열
		// List 계열 : 가변사이즈 배열 - 가장 많이 씀
	
		ArrayList al = new ArrayList();
		al.add(1);
		al.add(1.1);
		al.add("sss");
		al.add("sss");
		al.add("sss");
		System.out.println(al.size());
		
		ArrayList<String> al2 = new ArrayList<String>();
		al2.add("jj");
		al2.add("aa");
		al2.add("ss");
		al2.add("dd");
		System.out.println(al2.size()); // 몇개?
		System.out.println(al2.get(1)); // 몇번째 값?
		
		for (int i = 0; i < al2.size(); i++) {
			System.out.println(al2.get(i));
		}
		
		for (String s : al2) {
			System.out.println(s);
		}
		
		System.out.println("--------------");
		
		al2.add("ㅁ"); // 언제든 추가가능
		al2.add(1,"zzzzz"); // 원하는 위치에 추가가능
		al2.set(1, "hhhhh"); // 원하는 위치 수정 가능
		al2.remove(0);// 삭제가능 (원하는 위치)
		
		for (String ss : al2) {
			System.out.println(ss);
		}
		
		System.out.println("--------------");
		//<클래스명> : generic => 타입을 제한
							//=> 컴파일 단계에서 오류를 확인 가능
		// 정수 10 , 20 추가하고 다 출력
		
		//int <=> Integer (import)
		// double <=> Double
		//wrapper class => 기본형을 객체로 다루기 위함 => 기본형에 기능이 있다면 메모리 낭비
			
		//int a =0 ;
		//Integer aa =0;
		//aa.
		
		
 		ArrayList<Integer> al3 = new ArrayList<Integer>();
		al3.add(10);
		al3.add(20);
		al3.add(50);
		al3.add(32);
		al3.add(89);
		al3.sort(Comparator.naturalOrder());
		
		for (Integer i : al3) {
			System.out.println(i);
		}
		
		
		
		
		
		
		
		
		
		
		
	}
}
