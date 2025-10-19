package com.goodrich.exception;

public class predefinedExceptionDemo2 {

	public static void main(String[] args) {
		
		java.util.Date d=null;
		System.out.println(d); // OP: null; In lower version 1.6 or 1.5  it will through as NullpointerException
		
		String str=null;
		System.out.println(str);// OP: null
		
		int[] a= {1,2,3,4,5}; // Size: 5 but we are trying to access a[10] 
		System.out.println(a[10]); //
		

	}

}
