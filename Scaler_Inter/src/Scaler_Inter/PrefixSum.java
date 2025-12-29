package Scaler_Inter;

import java.util.Arrays;

public class PrefixSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// sum of odd indexed elements
		int A[] = { 2,3,1,6,4,5};
		int Q[][] = { {1,3}, {2,5}, {0,4}, {3,3}, {2,2}};
		
		//contruct a odd prefix array
		int pfodd[] =  new int[A.length];
		pfodd[0] = 0;
		for(int i=1; i<A.length; i++) {
			if(i%2 == 0) {
				pfodd[i] = pfodd[i-1];
			}
			else {
				pfodd[i] = pfodd[i-1] + A[i];
			}
			
		}
		
		System.out.println(Arrays.toString(pfodd));
		
		//Sum of all odd indexed arrays in the queries
		int ans[] = new int[Q.length]; 
		for(int i=0; i<Q.length; i++) {
			int L = Q[i][0];
			int R = Q[i][1];
			int sum=0;
			if(L==0) {
				sum = pfodd[R];
			}
			else {
				sum = pfodd[R] - pfodd[L-1];
			}
			System.out.println(sum);
			ans[i] = sum;
			
		}
		
		System.out.println(Arrays.toString(ans));
	}

	
}
