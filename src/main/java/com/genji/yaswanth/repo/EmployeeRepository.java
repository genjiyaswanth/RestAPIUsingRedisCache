package com.genji.yaswanth.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.genji.yaswanth.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
