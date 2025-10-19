package com.goodrich.usearelatonship;

class Account  // Contained 
{
	String accno;
	String accname;
	String accType;
	int balance=10000;
	
	public Account(String accno, String accname, String accType) {
		super();
		this.accno = accno;
		this.accname = accname;
		this.accType = accType;
		
	}
}
class Transaction // Container
{
	String tx_Id;
	String tx_Type;

	public Transaction(String tx_Id, String tx_Type) {
		super();
		this.tx_Id = tx_Id;
		this.tx_Type = tx_Type;
	}
	
	public void deposit(Account acc, int dept_Amt) // USE-A Relationship
	{
		int initial_amt=acc.balance; // 10000/-
		int total_Avl_Amt=initial_amt+dept_Amt;
		acc.balance=total_Avl_Amt;
		System.out.println("Transaction Details...!!");
		System.out.println("=========================");
		System.out.println("Transaction Id is:"+tx_Id);
		System.out.println("Account Number is:"+acc.accno);
		System.out.println("Account Type is:"+acc.accType);
		System.out.println("InitialAmount is:"+initial_amt);
		System.out.println("Deposit Amount is:"+dept_Amt);
		System.out.println("Total Aval Amount is:"+total_Avl_Amt);
		System.out.println("Transaction status:SUCCESS");
		System.out.println("***********THANK YOU VISIT AGAIN****************");
		
	}
	
}
public class UseARelationshipDemo {

	public static void main(String[] args) {
		Account acc =new Account("A-111", "Kalyan", "Savings");
        Transaction tx=new Transaction("T-111", "Deposit");
        tx.deposit(acc,5000);
	}

}
