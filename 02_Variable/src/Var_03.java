
public class Var_03 {
	public static void main(String[] args) {
		//2. 문자열 / 문자
		// String
		
		// 이름 저장
		String my_name = "ky";
		System.out.println(my_name);
		
		/* 
		 * 정수 : int
		 * 실수 : double
		 * 글자 : String
		 * 논리 : boolean
		 */
				
		// 개인정보 저장
		 // 이름, 나이, 키
		
		String name = "ky";
		int age = 30;
		double height = 173.5;
		
		System.out.println(name);
		System.out.println(age);
		System.out.println(height);

		String modle = "iphone";
		String maker = "Apple";
		double size = 5.6;
		int price = 1000;
		boolean stock = true;
		
		System.out.println("*******************");
		System.out.println(" ");
		System.out.println("모델명	: "+ modle);
		System.out.println("제조사	: "+ maker);
		System.out.println("디스플레이	: "+ size + "inch");
		System.out.println("가격	: " + price + "$");
		System.out.println("재고유무	: " + stock + "\n");
		System.out.println("*******************");
				
		
		System.out.printf("\n가격 : %d$ " , price  );
		System.out.printf("\n가격 : %s " , maker  );
		System.out.printf("\n가격 : %.1f " ,  size );
		// %d-정수형,%s- 문자형,%f- 소수형, %b-논리형
		
		
		
		
	}

}
