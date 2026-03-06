import java.util.Iterator;
import java.util.Scanner;

public class AMain_04 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int score[] = new int[4];
		// 4칸짜리 그릇
		/*
		 * for (int i = 0; i < score.length; i++) {
		 * System.out.printf("입력 받을 값 + %d\n",i+1); score[i]= sc.nextInt(); }
		 * 
		 * int total = 0; for (int i = 0; i < score.length; i++) { total += score[i]; }
		 * System.out.println(total);
		 * 
		 * int total2 = 0; for (int aa : score) { total2 += aa; }
		 * System.out.println(total2); // 결과 출력 // 1+2+3+4=10
		 * //System.out.printf("%d+%d+%d+%d%=d",score[0],score[1],score[2],score[3],
		 * total);
		 */ System.out.println();
		int all = 0;
		for (int i = 0; i < score.length; i++) {
			
			System.out.printf("입력%d: ", i+1 );
			score[i] = sc.nextInt();
			all += score[i];
		}

		for (int i = 0; i < score.length; i++) {

			if (i == score.length - 1) {
				System.out.printf("%d = ", score[i]);

			} else {
				System.out.printf("%d + ", score[i]);
			}

		}
		System.out.println(all);
	}
}
