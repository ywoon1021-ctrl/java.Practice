
public class SMain03 {
	public static void main(String[] args) {
		// 삼성 스토어
		// Samsung_product
		
		
		//플립 4, 110, 삼성
		
		Samsung_product flip4 =new Samsung_product("플립4", 110);
		//플립 5, 150, 삼성
		Samsung_product flip5 =new Samsung_product("플립5", 150);

		//버즈,, 80, 삼성
		Samsung_product buzz =new Samsung_product("버즈", 80);
		
		
		flip4.info();
		flip5.info();
		buzz.info();

		System.out.println(Samsung_product.getCnt());
		System.out.println(flip4);//=> 주소값 출력
		System.out.println(flip5);
		System.out.println(buzz);
		
		//1. 필드 "직접 접근 안되게" => private
		//2. 제조사는 무조건 삼성(상수)
		//3. 모든 제품은 오버로딩 생성자로 인스턴스화 = 기본 생성자 가시화 필요 x
		//4. 상품의 이름/ 가격은 수정 가능
			// 별도의 값 얻기도 가능 하게. => getter, setter
		//5. 상품 정보 출력 가능하게
		
		
		
		
		
		
}
	
	
}
