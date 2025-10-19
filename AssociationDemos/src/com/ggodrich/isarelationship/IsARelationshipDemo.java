package com.ggodrich.isarelationship;

class Employee
{
	String empId;
	String empName;
	String empAddr;
	
	public Employee(String empId, String empName, String empAddr) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empAddr = empAddr;
	}
	
	public void getEmpDetails()
	{
		System.out.println("Employee Details are..!!");
		System.out.println("========================");
		System.out.println("Employee Id is:"+empId);
		System.out.println("EMployee Name is:"+empName);
		System.out.println("EMployee Address is:"+empAddr);
	}
}

class Manager extends Employee
{
	public Manager(String empId, String empName, String empAddr) {
		super(empId, empName, empAddr);
		this.empId=empId;
		this.empName=empName;
		this.empAddr=empAddr;
	}
	public void getManagerDetails()
	{
		System.out.println("============================");
		System.out.println("Manager Details are :");
		System.out.println("=====================");
		getEmpDetails();
	}

}
class Accountant extends Employee
{
	public Accountant(String empId, String empName, String empAddr) {
		super(empId, empName, empAddr);
		this.empId=empId;
		this.empName=empName;
		this.empAddr=empAddr;	
		
	}
	
	public void getAccounanttDetails ()
	{
		System.out.println("============================");
		System.out.println("Accountant Details are...!!");
		System.out.println("============================");
		getEmpDetails();
	}
		
}
public class IsARelationshipDemo {

	public static void main(String[] args) {
		Manager mgr=new Manager("M-111", "KKK", "HYD");
		mgr.getManagerDetails();
		Accountant acc=new Accountant("A-111", "XXX", "HYD");
		acc.getAccounanttDetails();

	}

}
