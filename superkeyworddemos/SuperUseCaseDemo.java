class A
{
	A()
	{
      System.out.println("A-Default Cons...");
	}

	/*A(int i)
	{
     System.out.println("A-init ParamCons...");
	}*/
}
class B extends A
{
	/*B()
	{
      System.out.println("B-Default Cons...");
	}*/

	B(int i)
	{
	 super();
     System.out.println("B-init Param-Cons...");
	}
}
class C extends B
{
	/*C()
	{
	  System.out.println("C-Default Cons...");
	}*/

	C(int i)
	{
	  super(10);
      System.out.println("C-init Param-Cons...");
	}
}

class SuperUseCaseDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("SuperUseCaseDemo....!!");
		C c =new C(10);
		//C c1 =new C();
	}
}
