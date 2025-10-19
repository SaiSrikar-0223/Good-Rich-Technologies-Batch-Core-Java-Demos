package com.goodrich.stringdemos;

import java.util.StringTokenizer;

public class StringTokenizerDemo {

	public static void main(String[] args) {
		StringTokenizer st=new StringTokenizer("GoodRich IT Solutions..!!");
		System.out.println("No Of tokens:"+st.countTokens()); //OP: 3
		while(st.hasMoreTokens())
		{
			System.out.println(st.nextToken());
		}

	}

}
