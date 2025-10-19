class A 
{
   final void m1() // Overriden Method
	{
       System.out.println("A-class-Method-M1..!!");
	}
}

class B extends A
{
	void m1() // Override Method // OP: error: m1() in B cannot override m1() in A, overridden method is final
	{
     System.out.println("B-class-Method-M1..!!");
	}
}

class FinalMethodDemo1 
{
	public static void main(String[] args) 
	{
		System.out.println("FinalMethodDemo1...!!");
		A a =new A();
		  a.m1();
        A a1=new B();
		  a1.m1();
		   
	}
}
