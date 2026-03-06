import java.util.Random;

public class IsAMain03 {
	public static void main(String[] args) {

		// 랜덤 숫자뽑기 1~10중 (짝수만)
		Random r = new Random();
		int a = r.nextInt(10) + 1; //1~10

		if (a % 2 == 0) {
			System.out.println(a);
		}else {
			System.out.println(a+1);
		}

		// 랜덤만 뽑아주는 랜덤 박스
		
		Box b = new Box();
		System.out.println(b.nextInt(10));
		
	}

}
