class Employee
{
	String empId;
	String empName;
	String empAddr;

	Employee(String emp_id,String emp_name,String emp_Addr)  // Paraemeterized -Constructor
	{
		empId=emp_id;
		empName=emp_name;
        empAddr=emp_Addr;  
	}

	public void getEmployeeDetails()
	{
		System.out.println("EmployeeDetails are...!!");
		System.out.println("=======================");
		System.out.println("EmployeeId is :"+empId);
        System.out.println("EmployeeName is :"+empName);
        System.out.println("EmployeeAddr is :"+empAddr);
  
	}
}

class EmployeeDemo2
{
	public static void main(String[] args) 
	{
		System.out.println(" Employee Beans Constructors Demo..!!");
		System.out.println("=======================");

		Employee emp1=new Employee("A-111","Prem","Hyd");
		emp1.getEmployeeDetails();

        Employee emp2=new Employee("B-111","Shiva","Hyd");
		emp2.getEmployeeDetails();

        Employee emp3=new Employee("C-111","Yeshwant","Hyd");
		emp3.getEmployeeDetails();


	}
}
