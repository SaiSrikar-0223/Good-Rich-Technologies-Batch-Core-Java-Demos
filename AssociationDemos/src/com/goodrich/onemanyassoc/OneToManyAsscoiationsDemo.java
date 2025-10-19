package com.goodrich.onemanyassoc;

public class OneToManyAsscoiationsDemo {

	public static void main(String[] args) {
		
		Employee emp1=new Employee();
		
		emp1.setEmpNo(111);
		emp1.setEmpName("E-XXX");
		emp1.setEmpSal(50000);
		emp1.setEmpAddr("Hyd");
		
		Employee emp2=new Employee();
		
		emp2.setEmpNo(222);
		emp2.setEmpName("E-YYY");
		emp2.setEmpSal(60000);
		emp2.setEmpAddr("BGLR");
		
		Employee emp3=new Employee();
		
		emp3.setEmpNo(333);
		emp3.setEmpName("ZZZ");
		emp3.setEmpSal(70000);
		emp3.setEmpAddr("Chennai");

		Employee emps[]= {emp1,emp2,emp3};
		
		Department dept=new Department();
		dept.setDeptId("D-111");
		dept.setDeptName("ComputerScience");
		dept.setEmps(emps);
		
		dept.getDeptDetails();

	}

}
