class A
{
   static
   {
      System.out.println("Class-Loading...!!");
	}

	A()
	{ 
      System.out.println("Object-Creation..!!");
	}
}

class NewInstanceDemo2 
{
	public static void main(String[] args)throws ClassNotFoundException,InstantiationException,IllegalAccessException
	{
		System.out.println("NewInstanceDemo2...!!");
		Class c =Class.forName("A"); // Loading only the Class which is 'static class'
		Object obj=c.newInstance(); // Object Creation is done by using newInstance()
	}
}
