enum User_Status
{
  AVAIALABLE,BUSY,IDLE;
}

class EnumDemo1 
{
	public static void main(String[] args) 
	{
		System.out.println("EnumDemo1...!!");
		//User_Status userstatus=new User_Status();
		System.out.println("User Is Avaialble:"+ User_Status.AVAIALABLE);
        System.out.println("User Is BUSY:"+ User_Status.BUSY);
        System.out.println("User Is IDLE:"+ User_Status.IDLE);
	}
}
