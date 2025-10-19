package com.goodrich.associations;

class Account  // Account Entity 
{
	String accNo;
	String accName;
	String accType;
	
	public Account(String accNo, String accName, String accType) {
		super();
		this.accNo = accNo;
		this.accName = accName;
		this.accType = accType;
	}
	
}

class Employee // Employee Entity
{
	String empId;
	String empName;
	String empAddr;
	Account acc;  // Data Transmission or Data Navigation between Employee and Acount
	
	public Employee(String empId, String empName, String empAddr, Account acc) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empAddr = empAddr;
		this.acc = acc;
	}
	
	public void getEmployeeDetails()
	{
		
		System.out.println("Eployee Details are....!!");
		System.out.println("==========================");
		System.out.println("Employee Is :"+empId);
		System.out.println("EmployeeName Is:"+empName);
		System.out.println("EmployeeAddr Is: "+empAddr);
		System.out.println("========================");
		System.out.println("Account Details are ....!!");
		System.out.println("==========================");
		System.out.println("Account Number Is:"+acc.accNo);
		System.out.println("Account Name Is :"+acc.accName);
		System.out.println("Account Type Is:"+acc.accType);
			
	}
	
}

public class OneToOneAssocation {

	public static void main(String[] args) {

		Account acc = new Account("A-111", "GoodRich", "Savings");

		Employee emp = new Employee("E-111", "Prem", "Hyd", acc);

		emp.getEmployeeDetails();

	}

}
