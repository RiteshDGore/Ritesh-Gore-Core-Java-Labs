package com.ritesh.lab3.ex2;

public class Exercise2 {
	public static void main(String[] args) {
		String str = "Ritesh";
		StringBuffer sb = new StringBuffer(str);
		
		sb.reverse();
		
		System.out.println("Output: "+str + "|" + sb);
	}
}
