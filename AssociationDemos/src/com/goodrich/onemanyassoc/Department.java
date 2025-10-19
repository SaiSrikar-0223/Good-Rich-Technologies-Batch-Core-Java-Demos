package com.goodrich.onemanyassoc;

public class Department {
	
	private String deptId;
	private String deptName;
	private Employee emps[]; // emp[0] ,emp[1],emp[2]
	
	public String getDeptId() {
		return deptId;
	}
	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}
	public String getDeptName() {
		return deptName;
	}
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}
	public Employee[] getEmps() {
		return emps;
	}
	public void setEmps(Employee[] emps) {
		this.emps = emps;
	} 
	
	public void getDeptDetails()
	{
	  System.out.println("Department Details are:");
	  System.out.println("=======================");
	  System.out.println("Department Id is:"+deptId);
	  System.out.println("Departmnet Name is:"+deptName);
	  System.out.println("=============================");
	  System.out.println("ENO\tENAME\tESAL\tEADDR");
	  System.out.println("=============================");
	  for(Employee e: emps)
	  {
		 System.out.println(e.getEmpNo()+"\t"); 
		 System.out.println(e.getEmpAddr()+"\t");
		 System.out.println(e.getEmpName()+"\t"); 
		 System.out.println(e.getEmpSal()+"\t");
		 System.out.println(e.getEmpAddr()+"\n");
	  }
	  	
	}
	
 }

