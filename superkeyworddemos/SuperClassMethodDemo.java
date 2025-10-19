class A
{
	void m1()
	{
      System.out.println("A -M1() method...!!");
	}
}
class B extends A
{
	void m2()
	{
      System.out.println("B -M2() method...!!");
	  m1(); // is used to refer the parent class metod thru inheritance
	  this.m1(); // is used to refer the parent class method by using 'this'keyword.
	  super.m1();// is used to refer the parent class method by using the 'super' keyword.
	}
	
}
class SuperClassMethodDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("SuperClassMethodDemo..!!");
		B b =new B();
		b.m2();

	}
}
