public class UserDefinedThrowkeywordDemo  {

	public static void main(String[] args) {
		
		String accNo=args[0];
		String accname=args[1];
		int pin_num=Integer.parseInt(args[2]);
		String accType=args[3];
		System.out.println("Account Details...!!");
		System.out.println("======================");
		System.out.println("Account Number is:"+accNo);
		System.out.println("Account Name is:"+accname);
		System.out.println("Pin Number is:"+pin_num);
		System.out.println("AccType is :"+accType);
		
		if(pin_num>=1000 && pin_num<=9999)
		{
			System.out.println("============================");
			System.out.println("It is a Valid Pin Number..!!");
		}
		
		else {
			throw new RuntimeException("Invalid PIN Number ,please enter a Valid 4 digit pin Number");
		}
	
	}

}