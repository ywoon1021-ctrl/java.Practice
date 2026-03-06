
public class Calc {
// 같은 이름의 메서드를 파라미터의 타입 또는 갯수가 다르면 사용 가능
	// 숫자 2개를 넣으면 출력
	public static void add(int x, int y) {
		System.out.println(x + y);
	}

	public static void add(int x, int y, int z) {
		System.out.println(x + y + z);

	}

	public static void add(int x, int y, int z, int i) {
		System.out.println(x + y + z + i);

	}

	public static void add(double a, double b) {
		System.out.println(a + b);
	}

	public static void add(double a, double b, double c) {
		System.out.println(a + b + c);
	}

	// 몇개를 넣어도 다 더해주는
	public static void add_free(double... a) {
		System.out.println(a);
		int total = 0;
		for (double d : a) {
			total += d;
		}
		System.out.println(total);

	}

	// 몇개를 넣든 다 곱해주는
	public static void gob_free(double... a) {
		double total = 1;
		for (double d : a) {
			total *= d;
		}
		System.out.println(total);

	}
}
