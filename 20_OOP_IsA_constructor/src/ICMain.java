
public class ICMain {
	public static void main(String[] args) {

		// - 인스턴스 생성시 값 넣어서 생성 (전부)	- oc
		// - 모든 필드는 직접 접근 x				- private
		// - 값 수정 안되게, 따로 값 얻을 필요도 없음	- getter setter x
		

		Car sport_car = new Sport_car("람보르기니", "12가 1164");
		sport_car.info();
		System.out.println("__________");
		
		Car taxi = new Taxi("소나타", "12가 1554", 5000);
		taxi.info();
	
		System.out.println("__________");
		Car bus = new Bus("파란 버스", "12가 1514", 3);
		bus.info();
	}
}
