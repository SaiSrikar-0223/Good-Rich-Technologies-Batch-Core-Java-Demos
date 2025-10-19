interface I
{
	void m1();// Abstract Method
	void m2();// Abstract Method
	void m3();// Abstract Method
}
class A implements I
{
	public void m1()
	{
     System.out.println("A-class M1 Method...");
	}

	public void m2()
	{
     System.out.println("A-class M2 Method...");
	}

	public void m3()
	{
     System.out.println("A-class M3 Method...");
	}

	public void m4()
	{
     System.out.println("A-class M4 Method...");
	}
}
class InterfaceDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("InterfaceDemo...!!");
		I i=new A();
		  i.m1();
		  i.m2();
		  i.m3();
		  //i.m4();// Error: 

		  A a =new A();
		  a.m1();
		  a.m2();
		  a.m3();
		  a.m4();
	}
}
