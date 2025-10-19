class A
{
	void m1()
	{
      System.out.println("M1-Method of Class A");
	}
}
class B extends A
{
	void m2()
	{
      System.out.println("M2-Method of Class B");
	}
}
class UpCastingDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("UpCastingDemo..!!");
		B b =new B();
         A a =b; // UpCasting : 
		 a.m1();// OP: M1-Method of Class A
		// a.m2();// Error: error: cannot find symbol:   method m2() 
         b.m2();// OP: M2-Method of Class B
		 b.m1();//OP: M1-Method of Class A

	}
}
