import java.util.Scanner;

public class Test {
	public static void main(String[] args) {

		// 각월이 몇일 까지 있는지 알려주는 프로그램
		
		//ex) 1을 입력 하면 "31일까지" 출력
		
		// 31) 135781012
		// 30) 46911
		// 27) 2
		
		// 사용자에게 월 입력 받기
		
		// 판정 
		
		// 결과 출력
		// "31까지 있습니다."
		//@1~12 벗어난 숫자는 "입력 오류"
		
		Scanner sc = new Scanner(System.in);
		System.out.println("월을 입력해주세요");
				int mounth = sc.nextInt();
				
				/*switch (mounth) {
				
				case 1,3,5,7,8,10,12 :
					System.out.println("31까지있습니다.");
					break;
				case 4,6,9,11 :
					System.out.println("30까지있습니다.");
					break;
				case 2 :
					System.out.println("28까지있습니다.");
					break;

				default: 
					System.err.println("입력 오류");
					break;
				}*/
				
				if (mounth == 2) {
					System.out.println("28까지있습니다.");
				}else if (mounth == 1 || mounth == 3 || mounth == 5
						 || mounth == 7 || mounth == 8 || mounth == 10 || mounth == 12) {
					System.out.println("31까지있습니다.");
				}else if (mounth == 4 ^ mounth == 6 ^ mounth == 9 ^ mounth == 11 ) {
					System.out.println("30까지있습니다.");
				}else {
					System.err.println("입력 오류");
				}
				
				
		
	}
}
