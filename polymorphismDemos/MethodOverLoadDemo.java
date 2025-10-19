class A
{
	void add(int i, int j )
	{
      System.out.println(i+j);
	}

	void add(float i, float j )
	{
      System.out.println(i+j);
	}

	void add(String s1,String s2)
	{
      System.out.println(s1+s2);
	}

}
class MethodOverLoadDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("MethodOverLoadDemo...!!");
		A a =new A();
		a.add(10,20);
		a.add(23.55f,24.55f);
		a.add("GoodRich","ITSoluations");
	}
}
