package com.ritesh.lab3.ex4;

public class Exercise4 {
	public static int modifyNumber(int num) {
		StringBuffer sb = new StringBuffer(Integer.toString(num));
		StringBuffer ans = new StringBuffer("");
		
		for (int i = 0; i < sb.length() - 1; i++) {
            int digit1 = sb.charAt(i) - '0';
            int digit2 = sb.charAt(i + 1) - '0';

            ans.append(Math.abs(digit1 - digit2));
        }

        ans.append(sb.charAt(sb.length() - 1));

        return Integer.parseInt(ans.toString());
	}
	
	public static void main(String[] args) {
        int num = 56498;
        System.out.println(modifyNumber(num));
    }
}
