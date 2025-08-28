package com.Assignment4;

public class Numbers1to50 {
	public static void main(String[] args) {
		
		for(int i=1;i<=50;i++) {
			if(i%4==0)
				continue;
			if(i%25==0)
				break;
			System.out.println(i);
		}
	}
}
