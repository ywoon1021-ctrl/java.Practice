
public class OCMain_02 {
public static void main(String[] args) {
	
	
	
	// 프로그래머
		// 이름 나이 야근 여부 (속성)
		//일하는 기능(메서드)
		// 정보 출력가능 (메서드)
//	Programmer P = new Programmer();
//	System.out.println(P.nightDuty);
	Programmer P2 = new Programmer("yw", 10, false);
	P2.info();
	// 오버로딩 생성자로 객체를 생성할것 
		// 객체생성후 정보 출력
	System.out.println(P2.work("일"));
	
	//일하는 내용
	//	syso (p1.work("일"))===> " 개발하기 "출력
	//	syso (p1.work("퇴근"))===> " ㄳㄳ "출력
	
	//@ p1.work(); 		=> 콘솔에 "ㅋㅋ.." 출력
	
}
}
