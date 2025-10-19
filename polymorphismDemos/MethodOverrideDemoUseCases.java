class A
{
    //Case1:
	private void m1()
	{
      System.out.println("A-class M1-Method");
	}
}
class B extends A
{
	void m1()
	{
       System.out.println("B-class M1-Method");
	}
}
class MethodOverrideDemoUseCases 
{
	public static void main(String[] args) 
	{
		System.out.println("MethodOverrideDemoUseCases..!!");
		A a=new A();
		  a.m1();// error:  m1() has private access in A

	}
}
