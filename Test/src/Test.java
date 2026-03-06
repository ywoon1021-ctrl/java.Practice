
public class Test {
	public static void main(String[] args) {

//		스스로 실습(★★★) , 필기해라
//		화면과 같이 출력하시오 (항목 꽤 많은 것)
//		지시된 방법과 같이 항목이름, 가격, 수량, 과세여부를 배열로 사용 
//		항목은 30개 이상 자율적으로 값을 만드셔요
//		과세,세액은 계산(딱 보면 세액은 10%이다)
//		시간, 일자 출력 칸은 시스템시간정보를 출력
//		비과세품목은 항목번호 다음에 *인쇄
//		그 외의 모든 출력내용은 임의로 출력, 단 항목은 하나도 누락 없이 작성 (연동모듈…까지.)
//		출력결과는 지시된 값을 바꿔가며 결과가 바뀐 것을 두 개 출력 할 것
//		당연히 콤마처리는 기본
//		2024년 영수증 바꿔보려고 했는데.. 이젠 앱으로 발행.. 앱에서도 칸 맞추기 하고 있음..ㅎㅎㅎ

		String [] item_name = {"초코파이","바나나우유","건포도","오렌지 주스", "초코에몽" };//품명
		int[] price = {1000,2500,3300,25000,100};//단가
		int[] num= {2,4,1,1,10};
		boolean[] textfree= {true,true,false,true,true};
		
		
//		System.err.println("	상품명	"+"단가	"+"수량	"+"금액	");
//		System.out.println("-------------");
		for (int i = 0; i < item_name.length; i++) {
			int itemTotal = price[i] * num[i];
			System.out.printf(
					"상품명 :",item_name[i] ,price[i]);
	}
		
		//
		
	}
}
