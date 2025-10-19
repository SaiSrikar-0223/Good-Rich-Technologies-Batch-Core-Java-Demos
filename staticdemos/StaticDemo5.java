class A
{
	int i=10;      // instance Variable
	static int j=10; // static variable
}

class StaticDemo5 
{
	public static void main(String[] args) 
	{
		System.out.println("StaticDemo5..!!");
		A a =new A();
		System.out.println(a.i+" "+a.j); // OP : 10 10
		a.i=a.i+1;
		a.j=a.j+1;
        System.out.println(a.i+" "+a.j); // OP: 11 11
		A a1 =new A();
        System.out.println(a1.i+" "+a1.j); // OP: 10 11
		a1.i=a1.i+1;
		a1.j=a1.j+1;
        System.out.println(a1.i+" "+a1.j); // OP: 11 12
        A a2 =new A();
        System.out.println(a2.i+" "+a2.j); // OP: 10 12
        a2.i=a2.i+1;
		a2.j=a2.j+1;
        System.out.println(a2.i+" "+a2.j); // OP: 11 13

        System.out.println("================"); 

        System.out.println(a.i+" "+a.j); // OP: 11 13
        System.out.println(a1.i+" "+a1.j); // OP:  11 13
        System.out.println(a2.i+" "+a2.j); // OP: 11 13

	}
}
