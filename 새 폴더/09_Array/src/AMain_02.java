
public class AMain_02 {
	public static void main(String[] args) {

		// 학생들의 일본어 점수
		// 들어올 요소를 모를때 (요소, element)
		int[] jpS = new int[5]; // 5칸짜리 배열.
		// index 색인 위치
		jpS[0] = 100;
		jpS[1] = 90;
		jpS[2] = 80;
		jpS[3] = 70;
		jpS[4] = 60;

		// 4번째 학생점수
		System.out.println(jpS[3] = 70);
		// 마지막 학생 점수
		System.out.println(jpS[4] = 60);

		// 값을 알고 있을때
		int ens[] = { 50, 60, 70, 80, 90 };

		System.out.println(ens[1]);
		// 몇칸 짜리 배열?
		System.out.println(ens.length);
		// 마지막 점수
		System.out.println(ens[ens.length - 1]);
		System.out.println("1.=============");

		// 전체 일어 점수 평균
		int avg = (jpS[0] + jpS[1] + jpS[2] + jpS[3] + jpS[4]) / jpS.length;
		System.out.println(avg);

		for (int i = 0; i < jpS.length; i++) {
			System.out.println(jpS[i]);
		}
		System.out.println("-------------");

		// 베프 (순차적, 증감 개념 없음)
		for (int val : ens) {
			System.out.println(val);
		}
		System.out.println("---------------");
		// jpS 2번째 학생 점수 출력
		System.out.println(jpS[1]);
		System.out.println("----------");
		// jpS는 몇칸짜리 배열?
		System.out.println(jpS.length);
		System.out.println("----------");
		// for 로 하나씩 출력
		for (int i = 0; i < jpS.length; i++) {
			System.out.println(jpS[i]);
		}
		System.out.println("----------");
		// foreach로 하나씩 출력
		for (int a : jpS) {
			System.out.println(a);
		}
		System.out.println("----------");

		// 도혁, 경용, 찬우

		String names[] = { "도혁", "경용", "찬우" };

		for (int i = 0; i < names.length; i++) {
			System.out.println(names[i]);
		}

		for (String name : names) {
			System.out.println(name);
		}

		System.out.println("----------");

		// 5칸 짜리 배열 - 정수 
		int a[] = new int[5];
		
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
		
		// 기본 초기값
		// int	  - 0
		// double - 0.0
		// string - null
		
		double b[] =new double[5];
		for (int i = 0; i < b.length; i++) {
			System.out.println(b[i]);
		}
		
		String c[] =new String[5];
		for (int i = 0; i < c.length; i++) {
			System.out.println(c[i]);
		}
		
/*		a[0]=1;
		a[1]=2;
		a[2]=3;
		a[3]=4;
		a[4]=5;*/
		
		for (int i = 0; i < c.length; i++) {
			a[i] =i+1;
			 //java.lang.ArrayIndexOutOfBoundsException
			System.out.println(a[i]);
		}
		
		// 저장된거 다 더하기
		 int all = 0;
		for (int i = 0; i < c.length; i++) {
			all += a[i];
		}
		System.out.println(all);
		
		// 위에꺼 foreach
		
		int all2 = 0;
		for (int aaa : a) {
			all2 += aaa;
		}
		System.out.println(all2);
		System.out.println("----------");
		// jp test 평균값 출력
		int total = 0;
		for (int i = 0; i < jpS.length; i++) {
		
			total += jpS[i]/jpS.length ;	
			
		}System.out.println(total);
		System.out.println("===========");
		
		int total1 =0;
		for (int score : jpS) {
			total1 += score /jpS.length;
		}
		System.out.println(total1);
		

		
		
		
	}
}
