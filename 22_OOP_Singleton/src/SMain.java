// Singleton pattern (객체를 유일하게 하나마나 만들어쓰고 싶을때)
public class SMain {
	public static void main(String[] args) {

		// 자기 자신 : 이름, 나이
		Me me = Me.getMe();
		System.out.println(me);
		System.out.println(me.hashCode());

		Me me2 = Me.getMe();
		System.out.println(me);
		System.out.println(me.hashCode());
		// => 주소값이 같다 => 같은 객체다.

		me.setName("Koy");
		me.setAge(32);
		System.out.println(Me.getMe());
		// 상수값의 속성은 바뀔수 있다. 다만 주소값(객체자체)는 변하지 않는다.
	}
}
