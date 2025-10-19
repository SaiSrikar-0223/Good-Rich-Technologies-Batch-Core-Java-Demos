interface I
{
	default void m1()
	{
      System.out.println("Interface DefaultMethod M1...!!");
	}
}
class A implements I
{

}
class DefaultInterfaceDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("DefaultInterfaceDemo...!!");
		I i=new A();
		  i.m1();
	}
}
