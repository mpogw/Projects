package comparators;

import java.util.Comparator;

import entity.Employee;

public class EmployeeSalaryComp implements Comparator<Employee>{
	@Override
    public int compare(Employee emp1, Employee emp2) {
        return Double.compare(emp1.getSalary(), emp2.getSalary());
    }
}


