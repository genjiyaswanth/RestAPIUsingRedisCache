package com.genji.yaswanth.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.genji.yaswanth.exception.EmployeeNotFoundException;
import com.genji.yaswanth.model.Employee;
import com.genji.yaswanth.repo.EmployeeRepository;
@Service
public class EmployeeService implements IEmployeeService {

	@Autowired
	private EmployeeRepository empRepo;
	@Override
	public Integer saveEmployee(Employee emp) {
		emp = empRepo.save(emp);
		return emp.getEmpId();
	}

	@Override
	@Cacheable(value = "employee" , key = "#id")
	public Employee getOneEmployee(Integer id)  {
		Optional<Employee> opt =empRepo.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new EmployeeNotFoundException("Employee with "+id+" does not exist");
		}
	}

	@Override
	public List<Employee> getAllEmployee() {
		List<Employee> empList = empRepo.findAll();
		return empList;
	}

	@Override
	@CachePut(value = "employee" , key ="#emp.empId")
	public Employee updateEmployee(Employee emp) {
		return empRepo.save(emp);

	}

	@Override
	@CacheEvict(value="employee", key="#id")
	public void deleteEmployee(Integer id) {
		empRepo.deleteById(id);
	}

}
