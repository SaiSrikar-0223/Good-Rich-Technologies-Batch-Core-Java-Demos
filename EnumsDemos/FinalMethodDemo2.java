class A 
{
    void m1() // Overriden Method
	{
       System.out.println("A-class-Method-M1..!!");
	}
}

class B extends A
{
	final void m1() // Override Method  ==> Overiden 
	{
     System.out.println("B-class-Method-M1..!!");
	}
}
class C extends B
{
	 void m1() // Override Method
	{
       System.out.println("C-class-Method-M1..!!");
	}
}

class FinalMethodDemo2
{
	public static void main(String[] args) 
	{
		System.out.println("FinalMethodDemo2...!!");
		A a =new A();
		  a.m1();
        A a1=new B();
		  a1.m1();
	}

}