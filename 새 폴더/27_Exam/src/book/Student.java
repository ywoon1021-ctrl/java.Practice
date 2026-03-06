package book;

public class Student {

	private String student_name;
	private int grade;
	private int money;
	
	public Student(String student_name, int money) {
		super();
		this.student_name = student_name;
		this.money = money;
	}
		public void take_bus(Bus bus) {
			bus.take(1000);
			this.money -= 1000;
			
		}
		public void info () {
			System.out.println(student_name +"남은 돈은"+ money + " 입니다.");
		}
		
		
	}
	
	


