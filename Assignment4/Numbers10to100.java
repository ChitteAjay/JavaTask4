package com.Assignment4;

public class Numbers10to100 {
	public static void main(String[] args) {
		for(int i=10;i<=100;i++) {
			if(i%2!=0 || i%3!=0)
				continue;
			if(i%2==0 && i%3==0)
				break;
		System.out.println(i);
	}
 }
		
}
