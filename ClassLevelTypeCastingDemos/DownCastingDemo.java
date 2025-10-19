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
class DownCastingDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("DownCastingDemo...!!");
		//UseCase1:
		A a =new A();
		B b=a; // OP: 
	}
}
