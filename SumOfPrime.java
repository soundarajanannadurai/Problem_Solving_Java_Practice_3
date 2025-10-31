/*
 * to find the given number is represented as a sum of two prime numbers.
 * N>=1
 */
package com.HandsOnappln;
import java.util.*;

public class SumOfPrime {
	public static boolean prime(int a) {
		for(int i=2;i<=a/2;i++) {
			if(a%i==0) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n=scan.nextInt(),i,j,sum=0;
		if(n<=3) {
			System.out.println("1,2 and 3 cannot write as a "
					+ "sum of two prime number.");
		}
		else {
			for(i=2;i<n;i++) {
				if(prime(i)) {
					for(j=2;j<n;j++) {
						if(prime(j)) {
							if(i+j==n) {
								System.out.println(i+" "+j);
								return;
							}
							if(i+j>n) {
								break;
							}
						}
					}
				}
			}
			System.out.println("cannot write as sum of two prime");
		}
		scan.close();
	}
}
