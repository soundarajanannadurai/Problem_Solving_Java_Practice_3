/*
 * to determine how many ways to express the given number as the sum of consective natural numbers.
 * n<=10^3.
 */
package com.HandsOnappln;
import java.util.*;

public class Ways {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter size: ");
		int n=scan.nextInt(),count=0,i,j,sum=0;
		for(i=1;i<=n/2+1;i++) {
			sum=i;
			for(j=i+1;j<n;j++) {
				sum+=j;
				if(sum==n) {
					count++;
				}
				if(sum>n) {
					break;
				}
			}
		}
		System.out.println(count);
		scan.close();
	}
}
