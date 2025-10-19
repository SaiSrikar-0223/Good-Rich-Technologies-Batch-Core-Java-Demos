@FunctionalInterface
interface I
{
  void m1(); // Abstract Method
  //void m5(); // Abstract Method :: error: Unexpected @FunctionalInterface annotation@FunctionalInterface^I is not a functional interfacemultiple non-overriding abstract methods found in interface IFunctionalInterfaceDemo.java:20: error: A is not abstract and does not override abstract method m5() in I
  default void m2() // Default Method
  {
    System.out.println("Default Method Fucntional Inetrface...!!");
   }
   static void m3() // Static Method
   {
      System.out.println("Static  Method-M3 Fucntional Inetrface...!!");
	}
   static void m4() // Static Method
   {
      System.out.println("Static  Method-M4 Fucntional Inetrface...!!");
	}
}
class A implements I
{
	public void m1()
	{
     System.out.println("M1-Method of class A...");
	}
}
class FunctionalInterfaceDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("FunctionalInterfaceDemo...!!");
		A a =new A();
		  a.m1();
		I.m3();
		I.m4();

		I i=new A();
		  i.m1();
	}
}

