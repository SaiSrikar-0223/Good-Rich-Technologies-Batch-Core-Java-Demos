class A
{
	A getRef1()
	{
		A a =new A();
		return a;
	}

	A getRef2()
	{
      return this; 
	}
}

class ThisKeywordObjectDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("ThisKeywordObjectDemo..!!!");

		A a =new A();
		  a.getRef1();
        A a1 =new A();
          a1.getRef1();
       System.out.println(a);// OP: A@15db9742
       System.out.println(a1);// OP: A@6d06d69c
	    A a3 =new A();
		a3.getRef2();
        System.out.println(a3);// OP: A@7852e922
		A a4=new A();
		a4.getRef2();
        System.out.println(a4);


	}
}
