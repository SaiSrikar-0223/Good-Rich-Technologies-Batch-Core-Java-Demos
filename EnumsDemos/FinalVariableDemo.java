class FinalVariableDemo 
{
	public static void main(String[] args) 
	{
		int i=10; // insatnc varaiable
		final int j=20;	// final Variable // OP: error: cannot assign a value to final variable j
		j=j+20;
		System.out.println("FinalVariableDemo..!!"); 
		
	}
}
