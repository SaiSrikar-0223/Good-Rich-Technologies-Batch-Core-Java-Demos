class A
{
   {
      System.out.println("Class-Loading...!!");
	}

	A()
	{ 
      System.out.println("Object-Creation");
	}
}

class NewInstanceDemo1 
{
	public static void main(String[] args) 
	{
		System.out.println("NewInstanceDemo1...!!");
		A a =new A();
	}
}
