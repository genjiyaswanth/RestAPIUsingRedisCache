package com.genji.yaswanth.service;

import java.util.List;

import com.genji.yaswanth.model.Employee;

public interface IEmployeeService {
	public Integer saveEmployee(Employee emp);
	public Employee getOneEmployee(Integer id);
	public List<Employee> getAllEmployee();
	public Employee updateEmployee(Employee emp);
	public void deleteEmployee(Integer id);
}
