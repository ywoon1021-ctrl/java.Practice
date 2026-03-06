
public class Car {

	// 모델명, 차량번호
	private String model;
	private String car_num;
	
 
	public Car(String model, String car_num) {
		
		this.model = model;
		this.car_num = car_num;
	}
	
 	void info () {
 		System.out.println("모델명: "+ model);
 		System.out.println("차량번호:"+car_num);
 	}
 	
 	
}
