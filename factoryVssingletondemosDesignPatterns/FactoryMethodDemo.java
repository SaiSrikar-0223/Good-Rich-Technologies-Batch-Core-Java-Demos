class A
{
  A()   // Constructor
{
   System.out.println("A-Cons");
 }
 void m1()  // Instance Method
{
    System.out.println("M1-Method");
}

static A getRef() // Factory Metod
	{
	A a = new A();
    System.out.println("Factory-Method");
	return a; 
  }
}
class FactoryMethodDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("FactoryMethodDemo..!!");
		A a =new A();
		  a.m1();
		A a1=A.getRef();
	}
}
