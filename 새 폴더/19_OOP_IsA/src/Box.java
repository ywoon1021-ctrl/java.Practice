import java.util.Random;

public class Box extends Random {
	
	// (상위, 상속, 부모, 슈퍼) 매서드 재정의
	@Override
	public int nextInt(int bound) {
		int temp =super.nextInt(bound);
		if (temp % 2 ==0 ) {
			return temp;
			
		}
		return nextInt(bound);
	}
	
	
}
