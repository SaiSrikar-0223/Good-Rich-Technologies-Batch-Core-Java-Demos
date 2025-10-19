package com.goodrich.stringdemos;

public class StringCompareToDemo {

	public static void main(String[] args) {
		System.out.println("CompareTo Method Demo..!!");
		String str1=new String("abc");
		String str2=new String("def");
		String str3=new String("abc");
		
		System.out.println(str1.compareTo(str2)); //OP:-3
		System.out.println(str2.compareTo(str3)); //OP: 3
		System.out.println(str3.compareTo(str1)); //OP: 0

	}

}
