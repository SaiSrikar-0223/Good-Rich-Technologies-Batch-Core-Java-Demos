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

class ThisKeywordObjectDemo2 
{
	public static void main(String[] args) 
	{
		System.out.println("ThisKeywordObjectDemo..!!!");
        System.out.println("===========================");
		A a =new A();  
       System.out.println(a.getRef1()); // OP: A@15db9742
       System.out.println(a.getRef1()); // OP: A@6d06d69c
	   System.out.println(a.getRef1()); // OP: A@7852e922
       System.out.println("===========================");
       System.out.println(a.getRef2()); // OP: A@4e25154f
       System.out.println(a.getRef2()); // OP: A@4e25154f
       System.out.println(a.getRef2()); // OP: A@4e25154f

	}
}
