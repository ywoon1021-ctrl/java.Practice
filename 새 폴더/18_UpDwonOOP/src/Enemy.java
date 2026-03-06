import java.util.Random;

public class Enemy extends Random {
	public int choose_n() {

		return super.nextInt(100) + 1;

	}

}
