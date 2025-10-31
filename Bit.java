/*
 * to find the sum of bit difference between all pairs of the array.
 */
package com.HandsOnappln;
import java.util.*;

public class Bit {
	public static int diff(int a,int b) {
		int c=a^b,d,count=0;
		for(int i=1;c>0;i++) {
			d=c&1;
			if(d==1) {
				count++;
			}
			c=c>>1;
		}
		return count;
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n=scan.nextInt(),i,j,sum=0;
		if(n==1) {
			System.out.println("Enter atleast two numbers.");
			return;
		}
		int[] arr=new int[n];
		for(i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		for(i=0;i<n;i++) {
			for(j=0;j<n;j++) {
				sum+=diff(arr[i],arr[j]);
			}
		}
		System.out.println(sum);
		scan.close();
	}
}
