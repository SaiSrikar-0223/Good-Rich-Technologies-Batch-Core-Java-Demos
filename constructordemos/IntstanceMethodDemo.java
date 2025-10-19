class A
{
	int i=m1(); // instance Method 'm1'

    A()  // Constructor
	{
     System.out.println("A-Cons"); // III priority
	}

	{
      System.out.println("IB - Block"); // Instance Block // II priority
	}

	void m2() // Normal Method because return type 'void'
	{
      System.out.println("M2-Method"); // IV priority
	}

	int m1() // Called Method
	{
       System.out.println("M1-Method"); // I Priority
	   return 20;
	}

}

class IntstanceMethodDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("IntstanceMethodDemo ...!!");
		A a = new A();
		  a.m1();
		  a.m2();
	}
}
