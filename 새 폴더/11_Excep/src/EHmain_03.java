
public class EHmain_03 {
	public static void main(String[] args) {
		try {
			test();
			int ar[] = { 10 };

			System.out.println(ar[1]);
		} catch (Exception e) {
			System.out.println("문제");
			e.printStackTrace();
		}
	}

	public static void test() throws InterruptedException{
		System.out.println("asd");
		System.out.println(10 / 0);

		Thread.sleep(1000);

	}
}
