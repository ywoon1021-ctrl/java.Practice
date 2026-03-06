public class RSMain_03 {
	public static void main(String[] args) {

		// 2중 for문

		for (int dan = 2; dan < 10; dan++) {
			System.out.println(dan + "단--------");
			for (int j = 1; j < 10; j++) {
				System.out.printf("%d x%d =%d\n", dan, j, dan * j);
			}
			System.out.println();
		}
	}

}
