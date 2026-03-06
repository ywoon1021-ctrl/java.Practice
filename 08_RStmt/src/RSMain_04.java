import java.util.Scanner;

public class RSMain_04 {
	public static void main(String[] args) {

		// 1+2+3+4....10 =55

		int a = 0;

		for (int i = 1; i < 11; i++) {
			a += i;
		}
		System.out.println("총합: " + a);

		// for (반복 횟수)
		// while(반복 조건)

		// 1+2+3+4... 몇까지 더하면 5000이 넘나요??

		// 10이 넘는지? 1+2+3+4+5
		int i = 1;
		int b = 0;
		while (b <= 10) {
			b += i++; // b=b+i //++i, i++ => 전위 후위 연산
			System.out.println(b);
		}
		System.out.println(i - 1 + "까지 더하면 10이 넘는다");

		Scanner sc = new Scanner(System.in);

		// 입력 받으때
		// 0을 넣으면 stop

		int c = 10;
		while (c != 0) {
			System.out.println("c:");
			c = sc.nextInt();
		}
		int aa = 0;
		while (true) {
			System.out.println("aa: ");
			aa = sc.nextInt();
			if (aa == 0) {
				break;
			}
		}
		System.out.println("===========");
		// 변수 aaa 에 10이 들어가면 stop (10이 종료 기능임을 가정)
		int aaa = 0;
		while (true) {
			System.out.println("aaa: ");
			aaa = sc.nextInt();
			if (aaa == 10)  break;
		}
	
		System.out.println("----------------");
		
		// 몇까지 더하면 500이 넘나요?
		int h = 0;
		int t = 1;
		while (true) {
			h+=t++;// h=h+t //0 =0+1
							//1=1+2
			if (h >= 500) 
				break;	
		System.out.println(h);
		}System.out.println(t-1 + "까지 더하면 500이 넘는다");
		// 변수가 안에 있으면 무한 루프
		
		// do- while 
		// 조건 여부와 상관 없이 한번은 실행 보장
		int x= 0;
		int x2= 0;
		
		do {
			x++;
			x2=+2;
		} while (x <-100);
		System.out.println(x);
		System.out.println(x2);
		
		
		
		
		
		
		
	}
}
