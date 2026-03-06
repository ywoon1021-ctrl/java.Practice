
public class RSMain_02 {
	public static void main(String[] args) {
		//무한 루프
		
		
//		for (int i = 0; true; i++) {
//			System.out.println(i);
//		}
		/*for (;;) {
			System.out.println("test");
		}*/
		
		
		int z = 0;
		for (;;) {
			System.out.println("for문 무한루프: "+ z);
			z++;
			if (z==3) {
				break;
			}
		}
		
		int x = 0;
		while (true) {
			System.out.println("while문 무한루프" + x);
		x++;
		if (x==3) {
			break;
		 }
		}
		
	}
}
