package com.example.simpleapi.model.Message;

public class Student {

    private String name;
    private Integer rollno;
    private String branch;
    

    public Student() {
    }

  

	public Integer getRollno() {
		return rollno;
	}

	public void setRollno(Integer rollno) {
		this.rollno = rollno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}



	public String getBranch() {
		return branch;
	}



	public void setBranch(String branch) {
		this.branch = branch;
	}

	
}