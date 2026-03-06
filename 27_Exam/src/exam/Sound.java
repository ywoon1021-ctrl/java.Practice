package exam;

interface Soundable {
	abstract void sound(); // 추상 메서드

}

class Cat implements Soundable {

	@Override
	public void sound() {
		System.out.println("야옹");
	}
}

class Dog implements Soundable {

	@Override
	public void sound() {
		System.out.println("멍");

	}
}

class Bird implements Soundable {

	@Override
	public void sound() {
		System.out.println("짹");

	}
}

public class Sound {

	public static void printsound(Soundable so) {
		so.sound();
	}

	public static void main(String[] args) {

		printsound(new Cat());
		printsound(new Dog());
		printsound(new Bird());

	}
}
