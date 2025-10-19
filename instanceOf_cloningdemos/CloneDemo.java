import java.lang.*;
class Student implements Cloneable
{
	String studId;
	String studName;
	String StudAddr;

	Student(String studId, String studName, String StudAddr)
	{
		this.studId=studId;
		this.studName=studName;
		this.StudAddr=StudAddr;
	}

  //Step2: Overriding the Object Class clone() 

	public Object clone()throws CloneNotSupportedException
	{
      return super.clone();
	}

 //Step3: Overriding the toString()
 
   public String toString()
	{
     System.out.println("Stduent Details are....!!");
	 System.out.println("==========================");
	 System.out.println("Stduent Id is:"+studId);
	 System.out.println("Stduent Name is:"+studName);
     System.out.println("Stduent Address is:"+StudAddr);
	 return "";
	}

}

class CloneDemo 
{
	public static void main(String[] args)throws  CloneNotSupportedException
	{
		System.out.println("CloneDemo...!!");
		Student std1=new Student("S-111","S-XXX","HYD");
		System.out.println("Student Class Object Before Cloning..!!");

        System.out.println("========================================");
		System.out.println(std1);
        System.out.println("========================================");
        
        Student std2=(Student)std1.clone(); //Step3:calling the clone method on which object needs to be cloned
		System.out.println("Student Class Object After Cloning..!!");
		System.out.println("========================================");
        System.out.println(std2);

	}
}
