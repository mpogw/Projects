package comparators;

import java.util.Comparator;

import entity.Employee;

public class EmployeeLevelComp implements Comparator<Employee> {
	@Override
    public int compare(Employee emp1, Employee emp2) {
        return emp1.getLevel().compareTo(emp2.getLevel());
    }
}

