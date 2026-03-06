
public class Taxi extends Car {

	private int pay;

	public Taxi(String model, String car_num, int pay) {
		super(model, car_num);
		this.pay = pay;
	}



	@Override
	void info() {
		// TODO Auto-generated method stub
		super.info();
	System.out.println("요금:"+pay);
	}
		
		
	}
	

