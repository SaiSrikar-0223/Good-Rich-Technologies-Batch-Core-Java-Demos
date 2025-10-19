class A
{
    //Case3:
	 final void m1()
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
class MethodOverrideDemoUseCase3
{
	public static void main(String[] args) 
	{
		System.out.println("MethodOverrideDemoUseCase3..!!");
		A a=new A();
		  a.m1(); //  error: m1() in B cannot override m1() in A overridden method is final

	}
}