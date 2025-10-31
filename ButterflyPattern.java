/*
 * to print butterfly pattern
 */
package com.HandsOnappln;
import java.util.*;
public class ButterflyPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt(),i,j,k;
		for(i=0;i<n;i++) {
			for(j=0;j<=i;j++) {
				System.out.print("*");
			}
			for(j=0;j<n-i-1;j++) {
				System.out.print(" ");
			}
			for(j=0;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		for(i=0;i<n-1;i++) {
			for(j=0;j<n-i-1;j++) {
				System.out.print("*");
			}
			for(j=0;j<=i;j++) {
				System.out.print(" ");
			}
			for(j=0;j<n-i-1;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
