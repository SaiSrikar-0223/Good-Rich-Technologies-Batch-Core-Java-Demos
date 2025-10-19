package com.goodrich.stringbuilderdemos;

public class StringBuilderDemo {

	public static void main(String[] args) {
		StringBuilder sb=new StringBuilder();
		System.out.println(sb.capacity()); // OP: 16
		StringBuilder sb1=new StringBuilder("GoodRich IT Solutions..!!");
		StringBuilder sb2=sb1.append(sb1);
		System.out.println(sb2);// OP: GoodRich IT Solutions..!!GoodRich IT Solutions..!!
	}

}
