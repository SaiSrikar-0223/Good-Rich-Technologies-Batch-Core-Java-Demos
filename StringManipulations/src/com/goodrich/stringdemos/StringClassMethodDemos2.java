package com.goodrich.stringdemos;

public class StringClassMethodDemos2 {

	public static void main(String[] args) {
		 String str=new String("GoodRich IT Solutions..!!");
		 System.out.println(str.length()); // OP: 25
		 System.out.println(str.startsWith("Good")); // OP:true
		 System.out.println(str.endsWith("Solutions..!!"));//OP: true
		 System.out.println(str.contains("IT"));//OP: true
		 System.out.println(str.contains("Sofware"));// OP:false
		 
		 System.out.println(str.replace('G', 'g'));// OP:goodRich IT Solutions..!!
		 System.out.println(str.charAt(6)); // OP: c
		 System.out.println(str.indexOf("So")); // OP: 12
		 System.out.println(str.lastIndexOf("on"));//OP:18
		 System.out.println(str.substring(6));// OP:ch IT Solutions..!!
		 System.out.println(str.substring(6, 10));// OP:ch IT

	}

}
