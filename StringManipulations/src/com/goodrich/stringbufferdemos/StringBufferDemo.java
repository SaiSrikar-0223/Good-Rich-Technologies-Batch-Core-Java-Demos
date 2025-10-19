package com.goodrich.stringbufferdemos;

public class StringBufferDemo {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer();
		System.out.println(sb.capacity());// OP: 16
		StringBuffer sb1=new StringBuffer(10);
		System.out.println(sb1.capacity());//OP: 10
		StringBuffer sb2=new StringBuffer("welcome");
		System.out.println(sb2.length());//OP:7
		System.out.println(sb2.capacity());//OP:16+7 = 23 
		
		StringBuffer sb3=new StringBuffer("GoodRich IT Solutions..!!");
		StringBuffer sb4=sb3.append("GoodMorning");
		System.out.println(sb4);
		
		StringBuffer sb5=sb3.insert(0, "Good Morning ");
		System.out.println(sb5);// OP: Good Morning GoodRich IT Solutions..!!GoodMorning

	}

}
