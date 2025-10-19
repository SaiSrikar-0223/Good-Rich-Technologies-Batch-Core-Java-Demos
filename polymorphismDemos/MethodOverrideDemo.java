class Loan
{
	public float getIR()
	{
	return 7.5f;
	}
}
class GoldLoan extends Loan
{
    public float getIR()
	{
	return 10.5f; 
	}
}

class StudyLoan extends Loan
{
    public float getIR()
	{
	return 8.5f; 
	}
}

class MethodOverrideDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("MethodOverrideDemo..!!");
		Loan loan =new Loan();
		    System.out.println(loan.getIR());
        Loan goldLoan=new GoldLoan();
		    System.out.println(goldLoan.getIR()); 
        Loan studyLoan=new StudyLoan();
		    System.out.println(studyLoan.getIR()); 

	}
}
