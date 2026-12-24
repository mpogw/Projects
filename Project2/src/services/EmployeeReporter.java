package services;

import java.util.SortedMap;
import entity.Employee;
import util.EmployeeMocker;
import java.util.ArrayList;
import java.util.List;

public interface EmployeeReporter {

	public void displayEmployeesById();
	public void displayEmployeesByFirstName();
	public void displayEmployeesByLastName();
	public void displayEmployeesByTitle();
	public void displayEmployeesBySalary();
	
}
