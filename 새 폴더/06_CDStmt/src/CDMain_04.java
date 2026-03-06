
public class CDMain_04 {
	public static void main(String[] args) {

		//if, eles if (여러 조건중 하나만 )
		
		/*int a = 12;
		if (a % 5 == 0 ) {
			System.out.println(a + "는 5의 배수");	
		}else if (a % 2 ==0 ) {
			System.out.println(a + "는 2의 배수");
		}else if (a % 4 == 0) {
			System.out.println(a + "는 4의 배수");
		}else {
			System.out.println(" 해당 없음 ");*/

		
		// 이슈
		// ex) 4 => 2배수, 4배수
		//	   6 => 2배수
		
		int a1 = 0;
		if (a1 % 5 == 0 && a1 !=0) {
			System.out.println(a1 + "는 5의 배수");	
		}
		if (a1 % 4 == 0 && a1 !=0) {
			System.out.println(a1 + "는 4의 배수");
		}
		if (a1 % 2 == 0&& a1 !=0) {
			System.out.println(a1 +"는 2의 배수");
		}
		if (a1 == 0 || a1 % 5 != 0 && a1 % 4 != 0 && a1 % 2 != 0)
			System.out.println(" 해당없음");
		
		
		
		
	}
}
