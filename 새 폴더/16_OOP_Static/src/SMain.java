
public class SMain {
	public static void main(String[] args) {
		//public = 내클래스 다른 클래스
		//static = 클래스 안에서만
				
		//private = 메서드안에서만 		
		
		//void = 이 클래스의 리턴값이 없어도 되니까
		
		// 품명, 가격, 브랜드 	속성요구 없었음
		
		
		// 계산기 
			// 기능
			// 
		
		// 클래스명. static메서드()
		Calc.add(1, 3);// 객체 생성없이 쓸수 있음
		//static에생성
		
		Calc cal =new Calc(); //new => 객체
		cal.add(0, 0, 0);
		
		cal.add(0, 0);
		
		// cal add( ) static을 왜 붙힐까?? => 객체를 안만들려고
		// 왜 안만듬? => 만들 필요가 없으니까
		// 왜 필요가 없음? => 표현할 속성이 없기 때문에 (고유한 그 계산기 표현에 대한 니즈가 없으니까=> 계산기명, 가격등등) 
	 
		// 그럼 static을 안붙히면 객체 안만들고는 못씀? => ㅇㅇ
		
		
		
		
		
		
	}

}
