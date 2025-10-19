class A
{
	int i=10;
	int j=20;
    A(int i, int j)
	{
      System.out.println(i+" "+j);    // OP : 30,40
	  System.out.println(this.i +" "+this.j); // OP:10,20
	} 

}

class ThisKeywordVariableDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("ThisKeywordVariableDemo...!!");
		A a =new A(30,40);
	}
}
