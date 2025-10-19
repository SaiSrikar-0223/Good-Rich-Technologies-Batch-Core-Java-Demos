package com.goodrich.associations;

class Branch
{
	String branchId;
	String branchName;
	
	public Branch(String branchId, String branchName) {
		super();
		this.branchId = branchId;
		this.branchName = branchName;
	}
		
}

class Student
{
	String studId;
	String studName;
	String studAddr;
	Branch branch;
	
	public Student(String studId, String studName, String studAddr, Branch branch) {
		super();
		this.studId = studId;
		this.studName = studName;
		this.studAddr = studAddr;
		this.branch = branch;
	}
	
	public void getStudentDetails()
	{
		
		System.out.println("Student Details are...!!");
		System.out.println("=======================!");
		System.out.println("Student Id is:"+studId);
		System.out.println("Student Name is:"+studName);
		System.out.println("Student Addr is :"+studAddr);
		System.out.println("Branch Id is:"+branch.branchId);
		System.out.println("Branch Name is:"+branch.branchName);
		System.out.println("");
	
	}
	
	
}

public class ManyToOneAssociation {

	public static void main(String[] args) {
		 Branch branch= new Branch("B-111", "ComputerScience");
		 
		 Student std1=new Student("S-111", "Yeshwanth", "Hyd", branch);
		 Student std2=new Student("S-222", "Manasa", "Hyd", branch);
		 Student std3=new Student("S-333", "Prem", "HYD", branch);
		 
		 std1.getStudentDetails();
		 std2.getStudentDetails();
		 std3.getStudentDetails();

	}

}
