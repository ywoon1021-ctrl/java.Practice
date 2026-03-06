import java.util.Scanner;

public class Test_Login {
	public static void main(String[] args) {
	//login_system
		// id, pw
		
	// DB에 실제 존재하는 id, pw => 임의 생성 테스트
	
		String DB_id = "ky";
		String DB_pw = "ky1";
		
	//입력 받기
	Scanner sc = new Scanner(System.in);
	System.out.println("ID를 입력하시오" );
	String id = sc.next();
		// 판정	
	System.out.println("PW를 입력 하시오");
	String pw = sc.next();
	// 판정	
	
	// 문자열은 .equals, == 아님(int값)
		 
		/*if(!id.equals(DB_id)) {
			System.out.println("존재하않는 회원입니다.");
		}else if (id.equals(DB_id) && pw.equals(DB_pw)) {
			System.out.println("로그인 성공");
		}else {
			System.out.println("비밀번호가 일치 하지 않습니다.");
		}*/
		 
	if (id.equals(DB_id)) {
		if (pw.equals(DB_pw)) {
			System.out.println("로그인 성공");
		}else {
			System.out.println("pw 오류");
		}
	}else {
		System.out.println("id 오류");
	}
	
		 
		 
		// 둘다 맞음 "pass"
		// id가 틀렸으면? "존재하지 않는 회원 입니다."
		// pw가 틀렸으면? "비밀번호가 일치 하지 않습니다."
	
		
		
}
}
