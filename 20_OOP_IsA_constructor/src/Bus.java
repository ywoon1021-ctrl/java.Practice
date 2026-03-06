
public class Bus extends Car {

	private int num;

	public Bus(String model, String car_num, int num) {
		super(model, car_num);
		this.num = num;
	}
	
	@Override
	void info() {
		// TODO Auto-generated method stub
		super.info();
	System.out.println(num+"번 라인");
	
	}
}
