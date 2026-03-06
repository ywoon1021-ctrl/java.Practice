package book;

public class Bus {

	int bus_number;
	int passenger_count;
	int money;
	
	public Bus(int bus_number) {
		super();
		this.bus_number = bus_number;
	}
	public void take(int money) {
		this.money += money;
		passenger_count++;
		
	}
	public void info()	{
		System.out.println("버스"+ bus_number +"번의 승객은"+passenger_count+"명이고 수입은"+money+"입니다.");
		
		
	}	
}
