
public class Company {
	
	String name;
	String establishment;
	String location;
	
	

	public Company(String name, String establishment, String location) {
		super();
		this.name = name;
		this.establishment = establishment;
		this.location = location;
	}




	@Override
	public String toString() {
		return "Company [name=" + name + ", establishment=" + establishment + ", location=" + location + "]";
	}

	
	
	
}
