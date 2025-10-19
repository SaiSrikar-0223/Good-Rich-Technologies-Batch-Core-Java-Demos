class A
{
	void m1()
	{
     System.out.println("M1-Method of class A");
	}
}
class B extends A
{
	void m2()
	{
      System.out.println("M2-Method of class B");
	}
}
class DownCastingDemo1 
{
	public static void main(String[] args) 
	{
		System.out.println("DownCastingDemo1...!!");

		//UseCase2: Cast Operator:
		A a =new A();
		B b=(B)a; //OP: Exception in thread "main" java.lang.ClassCastException: A cannot be cast to B
	}
}
