/*
 * to find the median of two arrays with different size.
 */
package com.HandsOnappln;
import java.util.*;

public class Median {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter size of array 1 and 2: ");
		int n=scan.nextInt();
		int m=scan.nextInt(),i;
		float sum=0;
		int[] arr1=new int[n];
		int[] arr2=new int[m];
		int[] arr3=new int[m+n];
		for(i=0;i<n;i++) {
			arr1[i]=scan.nextInt();
			arr3[i]=arr1[i];
			sum+=arr3[i];
		}
		for(i=0;i<m;i++) {
			arr2[i]=scan.nextInt();
			arr3[i+n]=arr2[i];
			sum+=arr3[i];
		}
		Arrays.sort(arr3);
		if((n+m)%2!=0) {
			System.out.println(arr3[(n+m)/2+1]);
		}
		else {
		System.out.println(sum/(n+m));
		}
	}
}
