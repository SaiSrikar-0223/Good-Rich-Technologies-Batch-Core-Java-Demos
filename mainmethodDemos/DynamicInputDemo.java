import java.util.Scanner;
class DynamicInputDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("DynamicInputDemo..!!");
		int x,y,add;
		Scanner sc =new Scanner(System.in);
		System.out.println("Please Enter the first Number:");
		 x=sc.nextInt();
		System.out.println("Please Enter the Second Number:");
		 y= sc.nextInt();
		add=add(x,y);
		System.out.println("Addition of 2 numbers are:"+add);  
	}

    public static int add(int a , int b)
	{
      int add=a+b;
	  return add;
	}
}
