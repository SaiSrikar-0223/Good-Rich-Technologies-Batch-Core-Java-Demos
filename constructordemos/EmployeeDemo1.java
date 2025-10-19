class Employee
{
	String empid;
	String empName;
	String empAddr;

	Employee()  // Default-Constructor
	{
       empid="387142";
	   empName="Kalyan";
	   empAddr="Hyd";
	}

	public void getEmployeeDetails()
	{
		System.out.println("EmployeeDetails are...!!");
		System.out.println("=======================");
		System.out.println("EmployeeId is :"+empid);
        System.out.println("EmployeeName is :"+empName);
        System.out.println("EmployeeAddr is :"+empAddr);
  
	}
}

class EmployeeDemo1 
{
	public static void main(String[] args) 
	{
		System.out.println("Default Employee Beans Constructors Demo..!!");
		System.out.println("=======================");
		Employee emp=new Employee();
		emp.getEmployeeDetails();

        Employee emp1=new Employee();
		emp1.getEmployeeDetails();


	}
}
