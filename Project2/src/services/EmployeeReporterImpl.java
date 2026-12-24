package services;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.SortedMap;
import java.util.TreeMap;

import comparators.EmployeeFirstNameComp;
import comparators.EmployeeIDComp;
import comparators.EmployeeLastNameComp;
import comparators.EmployeeLevelComp;
import comparators.EmployeeSalaryComp;
import util.EmployeeMocker;
import entity.Employee;

public class EmployeeReporterImpl implements EmployeeReporter {
	 
	
	public void displayEmployeesById() {
			EmployeeIDComp comp= new EmployeeIDComp();
		
	        SortedMap<Employee, Integer> sortedMap = new TreeMap<>(comp);
	
			for (Employee employee : EmployeeMocker.listOf8Employees) {
	            sortedMap.put(employee, employee.getID());
	        }
			System.out.println("Sorted by ID:");
			Set<Employee> map = sortedMap.keySet();
				for(Employee key:map) {
					int id=sortedMap.get(key);
					System.out.println("Employee Id: " + "->" +  id);
				}
	        
	       
}
	public void displayEmployeesByFirstName() {
		EmployeeFirstNameComp comp= new EmployeeFirstNameComp();
		SortedMap<Employee, String> sortedMap = new TreeMap<>(comp);
		
		for (Employee employee : EmployeeMocker.listOf8Employees) {
            sortedMap.put(employee, employee.getFirstName());
        }
		System.out.println("Sorted by First Name:");
		Set<Employee> keys = sortedMap.keySet();
			for(Employee emp: keys) {
				String name=emp.getFirstName();
				System.out.println("Employee Name: " + "->" + name );
			}
        
}
	public void displayEmployeesByLastName() {
		EmployeeLastNameComp comp= new EmployeeLastNameComp();
		SortedMap<Employee, String> sortedMap = new TreeMap<>(comp);
		
		for (Employee employee : EmployeeMocker.listOf8Employees) {
            sortedMap.put(employee, employee.getLastName());
        }
		System.out.println("Sorted by Last Name:");
		Set<Employee> map = sortedMap.keySet();
			for(Employee key:map) {
				String name=key.getLastName();
				System.out.println("Employee Last Name: " + "->" +  name);}
	}
	public void displayEmployeesByTitle() {
		EmployeeLevelComp comp= new EmployeeLevelComp();
		SortedMap<Employee, String> sortedMap = new TreeMap<>(comp);
		
		for (Employee employee : EmployeeMocker.listOf8Employees) {
            sortedMap.put(employee, employee.getLevel());
        }
		System.out.println("Sorted by Title:");
		Set<Employee> map = sortedMap.keySet();
			for(Employee key:map) {
				String level=key.getLevel();
				System.out.println("Employee Title: " + "->" +  level);}
	}
	public void displayEmployeesBySalary() {
		EmployeeSalaryComp comp= new EmployeeSalaryComp();
		SortedMap<Employee, Double> sortedMap = new TreeMap<>(comp);
		
		for (Employee employee : EmployeeMocker.listOf8Employees) {
            sortedMap.put(employee, employee.getSalary());
        }
		System.out.println("Sorted by Salary:");
		Set<Employee> map = sortedMap.keySet();
			for(Employee key:map) {
				Double salary=key.getSalary();
				System.out.println("Employee Id: " + "->" +  salary);
			}
	}
}
