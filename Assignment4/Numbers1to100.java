package com.Assignment4;

public class Numbers1to100 {

	public static void main(String[] args) {

		for(int i=1;i<=100;i++) {
			if(i%7==0)
				continue;
			if(i>70)
				break;
			System.out.println(i);
			
		}
	}

}
