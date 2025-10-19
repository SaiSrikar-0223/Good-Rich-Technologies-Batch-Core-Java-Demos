class A
{
	A()
	{
	  System.out.println("A-Default Cons....");
	}

	A(int i)
	{
      System.out.println("A-int-param Cons....");
	}
}
class B extends A
{
	B()
	{
	  super(10);
      System.out.println("B-Default Cons...");
	}
	//super(10);  error: illegal start of type
}
class SuperConstructorDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("SuperConstructorDemo..!!");
		B b=new B();
	}
}
