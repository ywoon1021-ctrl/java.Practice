
public class Var_02 extends Var_01 {

	public static void main(String[] args) {
		/*
        1. 기본형(primitive type) 변수
        - 정수형 : byte, short, int, long
        - 실수형 : float, double
        - 문자형 : char
        - 논리형 : boolean
        
        메모리 공간중 stack 영역에 실제 데이터가 저장
        stack 영역 데이터들은 프로그램 종료시 자동처리됨
        
        2. 참조형(reference type) 변수    
        객체의 참조 값을 나타내는 자료형
        - 문자열 : String
        실제 값은 heap영역에, stack에는 값이 있는 heap영역의
        번지수가 저장
        heap 영역은 수동으로 정리 해줘야됨 (C언어 등)
        자바는 자동처리됨 => GC (Garbage Collection)
        
        1.1 정수형 (소수점 없는 숫자)
        byte 127까지, short 32222까지, int 21억 .., long
        보통 int(default)
        
        */
		
		byte a = (byte) 127;
		System.out.println(a);

		//byte: -128~127(256)
		
		long b = 21000000000l;
		// 디폴트값이 int로 설정됨
		// 1.2 실수형 (소수점이 있는 숫자)
		// double (default)
	
		float eye_sight_1 =  0.8f;
		float eye_sight_2 =  (float) 0.8;
		
		double weight = 75.25;
		System.out.println(weight);

		// 한글자형
		char gender = '남';
		//char형은 ""x ,''o 	
	
		//1.4 논리형 (참/거짓) true/false
		
		boolean sold_out = true;
		System.out.println(sold_out);
		
		int c = 10;
		int d = 20;
		
		int e,f,g;
		e = 1;
		f = 2;
		g = 3;
	
		boolean judge =	c > f; 
		System.out.println(judge);
		
		System.out.println(e < g);
		
		// 3. 아무것도 없음 void
		
		
		
		
		
		
		
		
		
		
		
	}
	
}
