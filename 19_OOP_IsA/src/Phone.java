
public class Phone extends Product {

	private int dsize;
	private int size;
	private int weight;
	
	public Phone(String name, int price, int dsize, int size, int weight) {
		super(name, price);
		this.dsize = dsize;
		this.size = size;
		this.weight = weight;
	}

	
	@Override
	void info() {
		// TODO Auto-generated method stub
		super.info();
		System.out.println(dsize);
		System.out.println(size);
		System.out.println(weight);
	}

}
