package template;

public abstract class Car {

	abstract void drive();
	abstract void stop();
	
	public void startcar() {
		System.out.println("시동을 켭니다.");
	}

	public void turn_off() {
		System.out.println("시동을 끕니다.");
	}
	
	// 템플릿 메서드 (고정화)
	final public void run() {
		startcar();
		drive();
		stop();
		turn_off();
		
	}
	
}
