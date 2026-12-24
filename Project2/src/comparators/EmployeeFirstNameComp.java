package comparators;

import java.util.Comparator;

import entity.Employee;

public class EmployeeFirstNameComp implements Comparator<Employee> {
	@Override
	 public int compare(Employee emp1, Employee emp2) {
	        return emp1.getFirstName().compareTo(emp2.getLastName());
	    }
	}

