interface I
{
	static void m1()
	{
      System.out.println("Interface Static Method -M1");
	}
}

class StaticInterfaceDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("StaticInterfaceDemo..!!");
		I.m1();
	}
}
