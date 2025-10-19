class A
{
	int i,j;
	A()   // Default Constructor
	{
      System.out.println("Default-Cons -A ");
	}

	A(int i,int j) // Paremeterzed Constructor
	{
      System.out.println("Param-Cons -A ");
	}
}

class ConstructorDemo5 
{
	public static void main(String[] args) 
	{
		System.out.println("Default and Param ConstructorDemo5..!!");
		System.out.println("=====================================");
		A a =new A(); // OP : Default-Cons-A
		A a1 =new A(10,20); //OP: Param-Cons -A
		



	}
}
