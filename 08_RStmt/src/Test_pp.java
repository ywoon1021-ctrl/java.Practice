
public class Test_pp {
	public static void main(String[] args) {
// 피라미드를 만들자

		// (공백*5)*(공백*5)
		// (공백*4)*(공백*4)
		// (공백*3)*(공백*3)
		// (공백*2)*(공백*2)
		// (공백*1)*(공백*1)

		int st = 10;
		for (int i = 0; i <= st; i++) {
			System.out.print("\n");
			for (int j = 0; j < st - i; j++) {
				System.out.print(" ");
			}
			for (int j1 = 0; j1 < i; j1++) {
				System.out.printf("%2s", "赤");

			}

		}

	}
}
