
public class SMain02 {
public static void main(String[] args) {
	// apple  쇼핑몰
	// apple_goods
	// 품명 : 아이폰 6s, 가격: 120, 제조사: 애플
	Applegoods iphone =new Applegoods();
	iphone.name = "아이폰6s";
	iphone.set_price(0);
	
	iphone.set_price(150);
	iphone.info();
	System.out.println(iphone.getprice());
	
	System.err.println(iphone.cnt);
	// 품명 : 아이패드, 가격: 150, 제조사: 애플
	Applegoods ipad = new Applegoods("아이패드", 150);
	ipad.info();
	//ipad.MAKER= "삼성";
	// 상수화 되었으니 다른값을 못 넣음
	
	
	
	
	// 품명 : 에어팟, 가격: 30, 제조사: 애플
	Applegoods airpod = new Applegoods("에어팟",30);
	airpod.info();
	
	System.out.println(Applegoods.MAKER);
	// 객체가 없어도 쓸수 있는이유는 상수기때문
	
	System.out.println(Applegoods.cnt);
	
	
}
	
}
