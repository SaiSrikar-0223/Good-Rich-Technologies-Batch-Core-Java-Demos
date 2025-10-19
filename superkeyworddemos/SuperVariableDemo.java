class A
{
	int i=50;
	int j=100;
}
class B extends A 
{
   int i= 200;
   int j=300;
   B(int i,int j)
  {
     System.out.println(i+" "+j); 
	 System.out.println(this.i+" "+this.j);
	 System.out.println(super.i+" "+super.j);	
	}
}

class SuperVariableDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("SuperVariableDemo..!!");
		B b =new B(500,600);
	}
}
