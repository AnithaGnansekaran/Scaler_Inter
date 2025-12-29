package Scaler_Inter;

import java.util.*;

public class Sliding_window{
	public static void main(String args[]) {
		
		int arr[] = {-3, 4, -2, 5, 3, -2, 8, 2, -1, 4 };
		int k=4;
		
		//print max sub array sum of length k
		int maxsum = Integer.MIN_VALUE;
		
		int s=0, e=k-1;
		int sum=0;
		
		for(int i=s; i<=e; i++) {
			sum = sum + arr[i];
		}
		maxsum = Math.max(maxsum, sum);
		s++;
		e++;
		
		while(e<arr.length) {
			sum = sum + arr[e] - arr[s-1];
			maxsum = Math.max(maxsum, sum);
			s++;
			e++;
		}
 		
		System.out.println(maxsum);
		
		
		
	}
}