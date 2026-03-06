package book;

public class Main {
	public static void main(String[] args) {

		Student js =new Student("james", 5000);
		
		Bus bus100 =new Bus(100) ;
		js.take_bus(bus100);
		js.info();
		bus100.info();
	}
}
