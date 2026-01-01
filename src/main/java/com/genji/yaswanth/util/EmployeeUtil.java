package com.genji.yaswanth.util;

import com.genji.yaswanth.model.Employee;

public interface EmployeeUtil {

	public static void copyNonNullValues(Employee emp, Employee dbEmp) {
		if(emp.getEmpName()!=null) {
			dbEmp.setEmpName(emp.getEmpName());
		}
		if(emp.getEmpGender()!=null) {
			dbEmp.setEmpGender(emp.getEmpGender());
		}
		if(emp.getEmpAddress()!=null) {
			dbEmp.setEmpAddress(emp.getEmpAddress());
		}
	}
	
}
