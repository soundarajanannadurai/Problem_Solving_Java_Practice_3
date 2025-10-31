/*
 * to find how many pairs of array element's product is divisible by K
 */
package com.HandsOnappln;
import java.util.*;
public class ArrayPairs {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n,k,i,j,temp,count=0;
		n=scan.nextInt();
		int[] arr=new int[n];
		for(i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		k=scan.nextInt();
		for(i=0;i<n;i++) {
			for(j=i+1;j<n;j++) {
				if(((arr[i]*arr[j])%k)==0) {
					count++;
				}
			}
		}
		System.out.println(count);
		scan.close();
	}
}
