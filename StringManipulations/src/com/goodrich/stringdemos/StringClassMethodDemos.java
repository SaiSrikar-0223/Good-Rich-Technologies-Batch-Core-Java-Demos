package com.goodrich.stringdemos;

public class StringClassMethodDemos {

	public static void main(String[] args) {
		String str=new String("GoodRich IT Soultions..!!");
		String str1="GoodRich IT Solutions..!!";
		System.out.println(str);
		System.out.println(str1);
		System.out.println(str.length()); //OP: 25
		System.out.println(str.toLowerCase());
		
		String str3=str.concat("GoodMorning..!!");
		String str5=new String("GoodRich IT Soultions..!!");
		System.out.println(str3);
		String st4=str3+str; // '+' and 'concat'
		System.out.println(st4);
		
		System.out.println(str==str1);//OP: false
		System.out.println(str.equals(str3));//OP:false
		System.out.println(str.equals(str5));//OP: true
		
	}

}
