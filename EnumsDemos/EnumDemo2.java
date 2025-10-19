enum Mango
{
 A(100),B(200),C(300);
 int price; //
 Mango(int price)
{
  this.price=price;
}
 public int getPrice()
{
   return price;
 }
}

class EnumDemo2 
{
	public static void main(String[] args) 
	{
		System.out.println("EnumDemo2...!!");
		System.out.println("A- Grade Mangoes:"+Mango.A.getPrice());
        System.out.println("B- Grade Mangoes:"+Mango.B.getPrice());
		System.out.println("C- Grade Mangoes:"+Mango.C.getPrice());
	}
}
