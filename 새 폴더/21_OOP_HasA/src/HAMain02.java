
public class HAMain02 {
	public static void main(String[] args) {

		//회사
			// 회사명, 설립연도, 사옥 위치
			// 정보출력
		Company company = new Company("삼성", "1891", "서울시");
		System.out.println(company);
		
		// 제품
			// 품명, 가격
			// 정보출력
		Product product = new Product("S26", 11111, company);
		System.out.println(product);
		
	
	}
}
