package com.genji.yaswanth.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.genji.yaswanth.exception.EmployeeNotFoundException;
import com.genji.yaswanth.model.Employee;
import com.genji.yaswanth.service.IEmployeeService;
import com.genji.yaswanth.util.EmployeeUtil;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	private IEmployeeService empService;
	
	@PostMapping("/save")
	public ResponseEntity<String> saveEmployee(@RequestBody Employee emp){
		ResponseEntity<String> response = null;
		try {
			Integer id = empService.saveEmployee(emp);
			response = new ResponseEntity<String>(new StringBuffer()
					.append("Employee '")
					.append(id).append("' saved successfully")
					.toString(),HttpStatus.CREATED);
		}
		catch(Exception ex) {
			response = new ResponseEntity<String>(new StringBuffer()
					.append("Unable to save the employee:")
					.append(ex.getMessage())
					.toString()
					,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return response;
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<?> getEmployeeById(@PathVariable Integer id){
		ResponseEntity<?> response = null;
		try {
			Employee emp = empService.getOneEmployee(id);
			response = new ResponseEntity<Employee>(emp,HttpStatus.OK);
		}
		catch(EmployeeNotFoundException enfx) {
			throw enfx;
		}
		catch(Exception ex) {
			response = new ResponseEntity<String>(new StringBuffer()
					.append("Employee not found:")
					.append(ex.getMessage())
					.toString()
					,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return response;
	}
	
	@GetMapping("/all")
	public ResponseEntity<?> getAllEmployees(){
		ResponseEntity<?> response = null;
		try {
			List<Employee> list = empService.getAllEmployee();
			response = new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
		}
		catch(Exception ex) {
			response = new ResponseEntity<String>(new StringBuffer()
					.append("Unable to fetch the employees : ")
					.append(ex.getMessage())
					.toString()
					,HttpStatus.INTERNAL_SERVER_ERROR
					);
		}
		return response;
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<?> updateEmployee(@RequestBody Employee emp , @PathVariable Integer id){
		ResponseEntity<?> response = null;
		try {
			Employee dbemp = empService.getOneEmployee(id);
			EmployeeUtil.copyNonNullValues(emp, dbemp);
			empService.updateEmployee(dbemp);
			response = new ResponseEntity<String>( new StringBuffer()
					.append("Employee '")
					.append(id)
					.append("' saved successfully")
					.toString()
					,HttpStatus.RESET_CONTENT);
		}
		catch(EmployeeNotFoundException enfx) {
			throw enfx;
		}
		catch(Exception ex) {
			response= new ResponseEntity<String>(new StringBuffer()
					.append("Unable to update the employee:")
					.append(ex.getMessage())
					.toString()
					,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return response;
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Integer id){
		ResponseEntity<String> response = null;
		try {
			empService.deleteEmployee(id);
			response = new ResponseEntity<>(new StringBuffer()
					.append("Employee '")
					.append(id)
					.append("' delete successfully")
					.toString(),HttpStatus.NO_CONTENT);
		}
		catch(EmployeeNotFoundException enfx) {
			throw enfx;
		}
		catch(Exception ex) {
			response = new ResponseEntity<String>(new StringBuffer()
					.append("Unable to delete employee '")
					.append(id)
					.append("' : ")
					.append(ex.getMessage())
					.toString()
					,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return response;
	}
}
