final class A
{

}
class B extends A  // OP:  error: cannot inherit from final A
{
	
}

class FinalClassDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("FinalClassDemo...!!");
		A a =new A();

	}
}
