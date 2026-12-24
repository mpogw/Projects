package services;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

import comparators.EmployeeFirstNameComp;
import comparators.EmployeeIDComp;
import entity.Employee;
import util.EmployeeMocker;

public class WhimsicalToysEmployeeReporterImpl implements WhimsicalToysEmployeeReporter {

	public void FreeToy() {
		 EmployeeIDComp comp = new EmployeeIDComp();
		 SortedMap<Employee, Integer> IDComp = new TreeMap<Employee, Integer>(comp);
		 EmployeeMocker.listOf8Employees.stream().forEach(emp -> IDComp.put(emp, emp.getID()));
		 List<Object> ID = new ArrayList<Object>(IDComp.values());
		 Collections.shuffle(ID);
		 
		 System.out.println("The winner of a free toy is: " + ID.get(0));
	}
	public void UniqueName() {
		EmployeeFirstNameComp comp = new EmployeeFirstNameComp();
		SortedMap<Employee, String> NameComp = new TreeMap<Employee, String>(comp);
		 EmployeeMocker.listOf8Employees.stream().forEach(emp -> NameComp.put(emp, emp.getFirstName()));
		 System.out.println("Sort by Unique Name:");
		 Set<Employee> FName = NameComp.keySet();
		 for (Employee name : FName) {
			 System.out.println("ID: " + name.getID() +" Name: " + name.getFirstName());
		 }
		}
	public void PopularFirstName() {
		EmployeeFirstNameComp comp = new EmployeeFirstNameComp();
		SortedMap<Employee, String> NameComp = new TreeMap<Employee, String>(comp);
		EmployeeMocker.listOf8Employees.stream().forEach(emp -> NameComp.put(emp, emp.getFirstName()));
		Set<Employee> nameSet = NameComp.keySet();
		List<String>FirstNames = new ArrayList<>();
		for (Employee name:nameSet) {
			FirstNames.add(name.getFirstName());
		}
		Collection<Employee> emps= new ArrayList<>(nameSet);
		System.out.println("Sorted by Popular Name:");
		
		emps.stream().distinct().forEach(emp -> System.out.println("Person's First name:" + emp.getFirstName() +
				Collections.frequency(FirstNames, emp.getFirstName())));
	}
	public void LaxTix() {
		EmployeeIDComp comp = new EmployeeIDComp();
		SortedMap<Employee, Integer> IDComp = new TreeMap<Employee, Integer>(comp);
		EmployeeMocker.listOf8Employees.stream().forEach(emp -> IDComp.put(emp, emp.getID()));
		
		System.out.println("Order for Lax Tix:");
		List<Object> ID = new ArrayList<Object>(IDComp.values());
		
		Collections.shuffle(ID);
		ID.stream().forEach(emp-> System.out.println("Employee ID is:" + emp.toString()));
   
    }
       
	}

