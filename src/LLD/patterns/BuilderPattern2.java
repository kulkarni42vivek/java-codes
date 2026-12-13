package LLD.patterns;

class Employee{
	private int id ;
	private String name ;
	private String surname;
	
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getSurname() {
		return surname;
	}
	


	public Employee(EmployeeBuilder builder) {
		super();
		this.id = builder.id;
		this.name = builder.name;
		this.surname = builder.surname;
	}



	public static class EmployeeBuilder{
		private int id ;
		private String name ;
		private String surname;
		
		public EmployeeBuilder id(int id ) {
			this.id = id;
			return this;
		}
		public EmployeeBuilder name(String name) {
			this.name = name;
			return this;
		}
		public EmployeeBuilder surname(String surname) {
			this.surname = surname;
			return this;
		}
		
		Employee build(){
			return new Employee(this);
		}
	}
}
public class BuilderPattern2 {
	public static void main(String[] args) {
		
	}
}
