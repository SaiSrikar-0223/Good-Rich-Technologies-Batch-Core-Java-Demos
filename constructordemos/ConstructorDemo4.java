class  A
{
   static A()  
	{
      System.out.println("ACons"); //error: modifier static not allowed here
	}

   final A()  
	{
      System.out.println("ACons"); // error: modifier final not allowed here
	}

}
class  ConstructorDemo4
{
	public static void main(String[] args) 
	{
		System.out.println("ConstructorDemo4..!!");
		A a =new A(); // error: modifier static not allowed here
		
	}
}