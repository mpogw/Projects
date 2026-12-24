package main;

import java.util.ArrayList;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;


import comparators.EmployeeFirstNameComp;
import comparators.EmployeeIDComp;
import comparators.EmployeeLastNameComp;
import comparators.EmployeeSalaryComp;
import comparators.EmployeeLevelComp;
import entity.Employee;
import services.EmployeeReporter;
import services.EmployeeReporterImpl;
import services.WhimsicalToysEmployeeReporter;
import services.WhimsicalToysEmployeeReporterImpl;
import util.EmployeeMocker;

import java.util.logging.Logger;

public class App {
 	
	public static void main(String[] args){
 		
		
		List <Employee>employees = EmployeeMocker.listOf8Employees;
		
		EmployeeReporter employeeReporter = new EmployeeReporterImpl();
		WhimsicalToysEmployeeReporter whimsicalToysEmployeeReporter = new WhimsicalToysEmployeeReporterImpl();
 		 
		employeeReporter.displayEmployeesById();
		employeeReporter.displayEmployeesByFirstName();
		employeeReporter.displayEmployeesByLastName();
		employeeReporter.displayEmployeesByTitle();
		employeeReporter.displayEmployeesBySalary();
		
		whimsicalToysEmployeeReporter.FreeToy();
		whimsicalToysEmployeeReporter.UniqueName();
		whimsicalToysEmployeeReporter.PopularFirstName();
		whimsicalToysEmployeeReporter.LaxTix();
	
	}

 	
	
 	
}