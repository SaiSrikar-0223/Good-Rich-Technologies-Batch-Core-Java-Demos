class  A
{
    void A()  // Constructor :: Method with same Name as Class Name
	{
      System.out.println("ACons");
	}
}
class  ConstructorDemo2
{
	public static void main(String[] args) 
	{
		System.out.println("ConstructorDemo1..!!");
		A a =new A();
		a.A();
		
	}
}