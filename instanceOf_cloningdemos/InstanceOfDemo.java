class A
{
}
class B extends A
{
}
class C
{
}
class InstanceOfDemo 
{
	public static void main(String[] args) 
	{
		A a =new A();
		B b =new B();
		C c =new C();
		System.out.println("InstanceOfDemo...!!");
		System.out.println(a instanceof A); // OP:true
		System.out.println(b instanceof A); // Op:true
		System.out.println(a instanceof B); // OP:false
		System.out.println(c instanceof C); // OP: true
	}
}
