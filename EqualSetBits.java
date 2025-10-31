package com.HandsOnappln;
import java.util.*;

public class EqualSetBits {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int a=scan.nextInt();
		int b=scan.nextInt();
		int set=Integer.bitCount(b);
		int x=0;
		int bit=0;
		while(set>0) {
			if((a &(1<<bit))!=0) {
				x|=(1<<bit);
				set--;
			}
			bit++;
		}
		System.out.println(x);
		scan.close();
	}
}
