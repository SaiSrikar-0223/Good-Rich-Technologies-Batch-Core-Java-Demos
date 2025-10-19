class A
{
    //Case4:Static Methods can be overriden but it isn't Overiding it is said to be has shadowing.
	 static void m1()
	{
      System.out.println("A-class M1-Method");
	}
}
class B extends A
{
	static void m1()
	{
       System.out.println("B-class M1-Method");
	}

}
class MethodOverrideDemoUseCase4
{
	public static void main(String[] args) 
	{
		System.out.println("MethodOverrideDemoUseCase4..!!");
		A a=new A();
		  a.m1(); // OP: A-class M1-Method

	}
}