import com.ky.product.Computer;
import com.ky.product.Printer;
import com.ky.product.Scanner;// 패키지 경로

public class PMain {
	public static void main(String[] args) {
		// 프린터
			// 이름, 가격
		Printer printer = new Printer("샘송 프린터", 70);
		System.out.println(printer);
		// 스캐너
			// 이름, 가격
		Scanner scanner = new Scanner("샘송스캐너", 50);
		java.util.Scanner sc2 = new java.util.Scanner(System.in);

		
		// 컴퓨터 
			// 이름, 가격, cup, ram, hdd
		Computer com= new Computer("aa", 1, 2, 3, 4);
		com.cup = 11;
		//com.ram = 3; // protected 하위클래스 x
		//com.hdd = 1; // default 같은 패키지 x
		
		
		
	}
}
