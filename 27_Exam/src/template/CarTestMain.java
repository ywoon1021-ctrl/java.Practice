package template;


public class CarTestMain {
	public static void main(String[] args) {

	System.out.println("자율주행 자동차-----");	
	AiCar aiCar = new AiCar();
	aiCar.startcar();
	aiCar.drive();
	aiCar.stop();
	aiCar.turn_off();
	
	System.out.println("직접운전 자동차-----");	
	ManualCar manualCar =new ManualCar();	
	manualCar.run();
	
	
	}
}
