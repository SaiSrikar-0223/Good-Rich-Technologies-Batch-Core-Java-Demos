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
class DownCastingDemo2 
{
	public static void main(String[] args) 
	{
		System.out.println("DownCastingDemo2...!!");

		//UseCase3: Cast Operator:
		A a =new B();
		B b=(B)a; //OP:
	}
}
