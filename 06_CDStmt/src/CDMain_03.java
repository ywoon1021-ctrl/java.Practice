
public class CDMain_03 {
	public static void main(String[] args) {

		// if, eles if, eles (여러 조건중 하나만)

		int age = 10;

		// 펍에 입장

		// 1. 나이가 20 이상 이면 "이랏샤이"
		// 2. 15 <= 나이 < 20 이면 " 더크고 와라"
		// 3. 10 <= 나이 < 15면 " 나가"
		// 4. 나머지는 "넌 못 지나간다"

		if (age >= 20) {
			System.out.println("이랏샤이");
		} else if (age >= 15) {
			System.out.println("더 크고 와라");
		} else if (age > 10) {
			System.out.println("나가");
		} else {
			System.out.println("귀엽네");
		}
		
		// test 
		//키가 150 이상이면 welcom 
		//키가 130~150 이상이면 welcom fr
		//키가 100~130 이상이면 welcom by
		//키가 나머지면  hey
		
		int height = 125;
		if (height > 150) {
			System.out.println("welcom");
		} else if (height >= 130) {
			System.out.println("welcom fr");
		}else if (height >= 100) {
			System.out.println("welcom boy");
		}else {
			System.out.println("hey");
			
		}
		
		
	}
}
