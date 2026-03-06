
public class Samsung_product {
// 품명, 가격, 제조사	
	private String name;
	private int price;
	final static String MAKER = "Samsung";
	private static int cnt;
	
	
	public Samsung_product(String name, int price) {
		super();
		this.name = name;
		this.price = price;
		cnt++;// 갯수
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getPrice() {
		return price;
	}


	public void setPrice(int price) {
		this.price = price;
	}


	public static int getCnt() {
		return cnt;
	}


	public static void setCnt(int cnt) {
		Samsung_product.cnt = cnt;
	}


	public static String getMaker() {
		return MAKER;
	}
	

void info() {
	System.out.println(name);
	System.out.println(price);
	System.out.println(MAKER);
	System.out.println("------");
	
	
	
}

//toString
@Override
public String toString() {
	return "Samsung_product [name=" + name + ", price=" + price + "]";
}
	
	
	
	
}
