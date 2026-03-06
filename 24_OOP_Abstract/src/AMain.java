
public class AMain {
	public static void main(String[] args) {

		// 히어로. hero
		
		// 슈퍼맨
		Superman superman = new Superman();
		superman.attack();
		// 아이언맨
		Ironman ironman = new Ironman();
		ironman.attack();
		// 헐크
		Hulk hulk = new Hulk();
		hulk.attack();

		Hero hero = new Superman();
		hero = new Ironman();
		hero = new Hulk();
		
		
	}
}
