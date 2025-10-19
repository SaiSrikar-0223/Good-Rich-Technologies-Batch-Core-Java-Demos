class A
{
	A()  // Constructor method
	{
      System.out.println("A-Cons");
	}
	void m1()  // Current class Method
	{
      System.out.println("Method -M1");
	}

	void m2()
	{
      System.out.println("Method -M2");
	  m1();    // current class method called directly
	  this.m1(); // current class method called by using the 'this' keyword
	}
}


class ThisKeywordMethodDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("ThisKeywordMethodDemo...!!");
		A a =new A();
		a.m1();
		a.m2();
	}
}
