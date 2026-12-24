package comparators;

import java.util.Comparator;

import entity.Employee;

public class EmployeeIDComp implements Comparator<Employee> {
	@Override
	public int compare(Employee emp1, Employee emp2) {
        return Integer.compare(emp1.getID(), emp2.getID());
    }

}

