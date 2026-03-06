class Book {

	String title;
	int price;
	String publisher;
	String qulity;
	
	public Book() {
		// TODO Auto-generated constructor stub
	}

	public Book(String title, int price, String publisher, String qulity) {
		super();
		this.title = title;
		this.price = price;
		this.publisher = publisher;
		this.qulity = qulity;
	}
	void infor() {
		System.out.println(title);
		System.out.println(price);
		System.out.println(publisher);
		System.out.println(qulity);
		
	}
	
	
	
}

public class OCMain_03 {
	public static void main(String[] args) {
		Book book = new Book("프로그램 공부법", 9000, "한울림", "합격");
		// 책
		// 제목, 가격, 퍼블리셔, 품질여부
		// 정보출력

		// 오버로딩 생성자로 객체생성
		// 정보 출력하기
		book.infor();
	}

	
}
