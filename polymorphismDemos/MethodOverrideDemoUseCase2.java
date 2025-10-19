class A
{
    //Case2:
	 int m1()
	{
      System.out.println("A-class M1-Method");
	  return 10;
	}
}
class B extends A
{
	void m1()
	{
       System.out.println("B-class M1-Method");
	}

}
class MethodOverrideDemoUseCase2
{
	public static void main(String[] args) 
	{
		System.out.println("MethodOverrideDemoUseCase2..!!");
		A a=new A();
		  a.m1(); // error: m1() in B cannot override m1() in A return type void is not compatible with in

	}
}
