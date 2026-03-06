import java.util.Scanner;

public class Oper01 {
	public static void main(String[] args) {
		//improt cso
		
	int a = 0;	
	// 대입연산자 : = <= 같다는 뜻이 아니다. 오른쪽에 있는것을 왼쪽에 담은것 
	// 같다 : == <= 이게 같다
	int x = 10;
	
	// 키보드 입력 받을 준비
	Scanner keyboard = new Scanner(System.in);
		
	// 산술 연산자 : +-*/%
	
/*		System.out.println("y 값: ");
	int y = keyboard.nextInt();
		
	int hap,cha,gob,mok;
	hap = x + y;
	cha = x - y;
	gob = x * y;
	mok = x / y;
		
	int p = x % y;
	System.out.println(p); // % 나눈 나머지 값
	*/
	
	System.out.println("--------------");
	
	// 대입 연산자 : +=,-=,*=, /=
		
	System.out.println(x);
	
	x = x + 1; //x에 x+1을 다시 담았다
	
	System.out.println(x);
	
	x += 1; // 줄여쓴것
	System.out.println(x);
	
	x -= 2; // x = x - 2; 
	
	x *= 2; // x = x * 2;
	
	x /= 3; // x = x / 3;
	
	// 증감 연산자
	
	x++;	//1 증가
	System.out.println(x);
	x--;	//1 감소
	System.out.println(x);
	
	

	
	
}
}
