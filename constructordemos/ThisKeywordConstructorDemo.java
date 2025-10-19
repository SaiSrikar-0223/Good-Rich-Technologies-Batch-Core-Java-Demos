class A
{
	A()
	{
	 this(10);
     System.out.println("A default -cons");
	}

	A(int i)
	{
	 this(123.555f);
      System.out.println("A int -cons");
	}

    A(float f)
	{
     System.out.println("A float -cons");
	}
}

class ThisKeywordConstructorDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("ThisKeywordConstructorDemo..!!");
		A a =new A();
	}
}
