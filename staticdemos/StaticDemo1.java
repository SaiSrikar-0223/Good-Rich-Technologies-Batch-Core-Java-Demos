class A
{
	static int i=10; // static variables
	int j=10; // instance Variables
	static int k=m2(); // static calling method
	A()
	{
       System.out.println("A-cons");
	}
	
	void m1()  // instance Method
	{
      System.out.println("M1-Method");
	  System.out.println(j);
	  System.out.println(i);
	}

   static int m2() // Static called method
	{
		System.out.println("Static M2-Method");
		System.out.println(i);// Valid
		System.out.println(j); // OP:  error: non-static variable j cannot be referenced from a static context System.out.println(j);

	}

}
class StaticDemo1 
{
	public static void main(String[] args) 
	{
		System.out.println("StaticDemo1...!!");
        A a =new A();
		a.m1(); // OP:
	}
}
