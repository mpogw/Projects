package entity;

public class Employee {
	    public int id;
	    public String firstName;
	    public String lastName;
	    public String level;
	    public double salary;

	    public Employee(int id, String firstName, String lastName, String level, double salary) {
	        this.id = id;
	        this.firstName = firstName;
	        this.lastName = lastName;
	        this.level = level;
	        this.salary = salary;
	    }

		public Integer getID() {
			return id;
		}
		
		public String getFirstName() {
			return firstName;
		}
		
		public String getLastName() {
			return lastName;
		}
		public String getLevel() {
			return level;
		}
		public Double getSalary() {
			return salary;
		}

}
