import java.util.InputMismatchException;
import java.util.Scanner;

public class EHmain_02 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int x = 0;

		try {
			System.out.println("y: ");
			int y = sc.nextInt();
			System.out.println(x / y);

			int ar[] = { 10, 20 };
			System.out.println("배열 몇번? (0,1)");
			int i = sc.nextInt();
			System.out.println(ar[i]);

			Thread.sleep(1000);
		} catch (Exception e) {
			System.out.println("erro..");
			e.printStackTrace();
		}
		
		

		/*
		 * try { catch (ArithmeticException e) { System.out.println("/0 ㄴㄴ");
		 * e.printStackTrace(); } catch (InputMismatchException e) {
		 * System.out.println("정수만 입력 가능"); e.printStackTrace(); } catch
		 * (ArrayIndexOutOfBoundsException e) { System.out.println("0,1만 입력 가능"); }
		 * catch (Exception e) { System.out.println("erro.."); e.printStackTrace();
		 */
	}

	// Exception 종류가 많으니 하나로 퉁치자
	// 하지만 자주 문제가 될만한건 if문으로 빼자
}
