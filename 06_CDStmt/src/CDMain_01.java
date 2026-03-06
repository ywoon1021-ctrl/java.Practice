// 조건문 (conditional smtm)
public class CDMain_01 {
	public static void main(String[] args) {

		// if, eles (둘중 하나, 맞냐 아니냐)

		// 나이가 70이상이면 "안녕하십니까" 아니면 "안녕하세요"
		int age = 70;

		if (age >= 70) {
			System.out.println("안녕하십니까");
		} else {
			System.out.println("안녕하세요");

		}

		String a = age >= 70 ? "안녕하십니까" : "안녕하세요";
		System.out.println(a);

		// 나이가 홀수이고 10살미만이면 "ㅋㅋㅋ" 출력 아니면 "ㅎㅎㅎ" 출력
		// if / eles
		int age1 = 10;

		if (age % 2 == 1 && age< 10) {
			System.out.println("\"ㅋㅋㅋ\"");
		} else {
			System.out.println("\"ㅎㅎㅎ\"");
		}
		// 조건식 ? true값 : false값; 
		String a1 = age1 < 10 ? "ㅋㅋㅋ" : "ㅎㅎㅎ";
		System.out.println(a1);
		
		//나이가 1살 초과, 5살 미만이면 "ㅎㅅㅎ"출력
		
		int age2 = 30;
		if (age2 > 1 && age2 <5) {
			System.out.println("ㅎㅅㅎ");
		}
		
		
		//
		
		String yy = age2 > 1 && age2 <5 ? "gtg" : " ";
		
		// 성인 아이 동반 탑승이 가능?
		int height = 100;
		int age3 = 3;
		
		// age 가 30이 넘거나 age2가 3살 이상이고 키가 80이 넘으면 
		// 동반 탑승 가능 
		// 아니면 불가 출력
		
		//age > 20 || age2 >= 3 && height > 80
		
		if (age > 20 || age2 >= 3 && height > 80) {
			System.out.println("가능");
		} else {
			System.out.println("불가");
		}
		
		/*
		 t || t && t = t
		 
		 */
		
		
	}
}
