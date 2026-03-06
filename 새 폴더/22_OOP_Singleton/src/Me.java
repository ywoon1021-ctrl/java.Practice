// 싱글톤
public class Me {
	private String name;
	private int age;
	private static final Me ME = new Me("ky", 28);
	

	public static Me getMe() {
		return ME;
	}



	private Me() { 
		// public => private 타 클래스 잠가버리기
	}

	private Me(String name, int age) {
		// public => private 잠가버리기
		super();
		this.name = name;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override // toString
	public String toString() {
		return "ME [name=" + name + ", age=" + age + "]";
	}
	
	
}
