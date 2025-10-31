/*
 * to find how many subarrays with equal size contains 
 * equal number of 0,1,2
 */
package com.HandsOnappln;
import java.util.*;

public class SubArray {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int t=scan.nextInt();
		while(t-->0) {
			int n,i,j;
			n=scan.nextInt();
			int[] arr=new int[n];
			for(i=0;i<n;i++) {
				arr[i]=scan.nextInt();
			}
			int res=0;
			for(i=0;i<n;i++) {
				int c_0=0,c_1=0,c_2=0;
				for(j=i;j<n;j++) {
					if(arr[j]==0) {
						c_0++;
					}
					if(arr[j]==1) {
						c_1++;
					}
					if(arr[j]==2) {
						c_2++;
					}
					if(c_0==c_1 && c_1==c_2) {
						res++;
					}
				}
			}
			System.out.println(res);
		}
		scan.close();
	}
}
