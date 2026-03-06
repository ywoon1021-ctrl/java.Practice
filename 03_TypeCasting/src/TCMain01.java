
public class TCMain01 {
public static void main(String[] args) {
	// TC (형 변환) type casting
	// 그릇의 종류를 변환
	
		// 기본 자료형
		// 정수 : int
		// 실수 : double
	//int랑 int 연산 : 결과 int
	//int double 연산 : 결과 double
	
	double a = 10 / 4; //2.5
	System.out.println(a);
	
	// int 21억~~~ long (int 보다 큰거)
	
	int aa = 10;
	long bb = aa;		// int -> long (묵시적 형변환)
	
	System.out.println(bb);
	
	int cc = (int) bb;	// long -> int	(명시적 형변환)
	System.out.println(cc);
	
	
	// 마우스 커서로 에러 확인 
	// 형 변환이 가능 하다. (맞는 타입으로 캐스트)
	
	double dd = cc;		// int-> double (묵시적 형변환) double이 더큼
	int ee = (int) dd;	// double -> int (명형)
	
	
	int b = 5;
	System.out.println(ee + b);
	System.out.println("----------");
	
	String ff = ee +"";
	System.out.println(ff);
	
	System.out.println(ff + b);
	
	
	
	
	
}
}
