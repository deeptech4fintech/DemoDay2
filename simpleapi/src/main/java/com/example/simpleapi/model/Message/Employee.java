package com.example.simpleapi.model.Message;

public class Employee {
	private String Employeename;
    private Integer ID;
    private Double Salary;
    

    public Employee() {
    }


	public String getEmployeename() {
		return Employeename;
	}


	public void setEmployeename(String employeename) {
		Employeename = employeename;
	}


	public Integer getID() {
		return ID;
	}


	public void setID(Integer iD) {
		ID = iD;
	}


	public Double getSalary() {
		return Salary;
	}


	public void setSalary(Double salary) {
		this.Salary = salary;
	}


}
