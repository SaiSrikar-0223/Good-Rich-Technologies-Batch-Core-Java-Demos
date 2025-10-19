class A
{
  static A a =null; // static Instance variable 'a' with return type 'A'

  private A() // Constructor
  {

   }
 static A getRef()  // factory Method
	{
	 if(a==null)
		{
          a =new A();  // Singleton Design Patter or Object
		  return a;
		}
		else
		{
			return a;
		}
	}
}
class SingletonDesignPatternDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("SingletonDesignPatternDemo..!!");
		System.out.println(A.getRef());
		System.out.println(A.getRef());
		System.out.println(A.getRef());
	}
}
