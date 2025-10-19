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
        //System.out.println(this.i); //OP : error: non-static variable this cannot be referenced from a static context System.out.println(this.i);
	    //System.out.println(j);// OP : Error
		A a =new A();
		System.out.println(a.j); // OP: 10
		return 10;

	}

}
class StaticDemo4 
{
	public static void main(String[] args) 
	{
		System.out.println("StaticDemo4...!!");
        A a =new A();
		a.m1(); // OP:
		A a1 =null;
		//System.out.println(a1.j);// OP: Exception in thread "main" java.lang.NullPointerException
		System.out.println(a1.i); // OP: 10
	}
}
