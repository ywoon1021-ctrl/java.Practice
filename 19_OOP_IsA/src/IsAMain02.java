
public class IsAMain02 {


public static void main(String[] args) {
	
	// - 필드 직접 접근 x
	// - 나중에 값 수정 가능 하겟 , 생성할때 값 세팅도 가능 하게
	
	// 컴퓨터 : 품명, 가격, CPU, RAM, HDD
	// 정보 출력 가능
	Computer computer = new Computer("acer",150,"i7", 16, 500);
	computer.info();
	
	System.out.println("--------");
			
	// 핸드폰 : 품명, 가격, 디스플레이 사이즈, 무게
	// 정보 출력 가능
	Phone pohne = new Phone("s10", 120, 20, 20, 5);
	pohne.info();
	
	System.out.println("--------------");
	// 펜 : 품명, 가격	
	// 정보 출력 가능
	Pen pen = new Pen("모나미", 500);
	pen.info();
	

	
	
	
	
	
	
	
	
	
	
}
	
	
	
	
	
	
	
}
