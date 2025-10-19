class A
{
	int i,j,k; // instance variables	
	A()
	{
      System.out.println("A-Default-Constructor...!! ");
	}

	A(int i1)
	{
      i=i1;
	}

	A(int i1,int j1)
	{
      i=i1;
	  j=j1;
	}

   A(int i1,int j1,int k1)
	{
      i=i1;
	  j=j1;
	  k=k1;
	}

	void add()
	{
      System.out.println("Add of Numbers are:"+(i+j+k));
	}

}

class OverlaodedConstructorDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("OverlaodedConstructorDemo...!!");
		System.out.println("==============================");
		A a =new A();
		a.add();
		A a1=new A(10);
		a1.add();
		A a2=new A(10,20);
		a2.add();
		A a3=new A(10,20,30);
		a3.add();

	}
}
