
public class AMain_03 {
	public static void main(String[] args) {

		int aa[] = { 100, 200, 300, 400 };
		int[] bb = { 100, 200, 300 };

		int[] cc;
		cc = new int[] { 100, 200 };

		int[] dd = new int[1];
		dd[0] = 100;

		// 결과 출력 반복문 4개를써서
		// aa[0]= 100 aa[1] =200 aa[2]

		for (int i = 0; i < aa.length; i++) {
			System.out.printf("aa[%d]= %d \t", i, aa[i]);
		}
		System.out.println();
		for (int i = 0; i < bb.length; i++) {
			System.out.printf("bb[%d]= %d\t", i, bb[i]);
		}
		System.out.println();
		for (int i = 0; i < cc.length; i++) {
			System.out.printf("cc[%d]= %d\t", i, cc[i]);
		}
		System.out.println();

		int i = 0;
		for (int ss : aa) {
			System.out.printf("aa[%d]= %d\t", i, ss);
			i++;
		}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}
	
}
