package template;

public class ManualCar extends Car {

	@Override
	void drive() {
		System.out.println("직접 주행 합니다.");
		System.out.println("직접 핸들을 조작합니다.");
	}

	@Override
	void stop() {
		System.out.println("브레이크로 정지합니다.");
	}

}
