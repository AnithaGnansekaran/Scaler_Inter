package Scaler_Inter;

import java.util.Arrays;

public class No_even_elements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int A[] = {2,7,9,3,6,8,5};
		int Q[][] = { {3,6}, {1,2}, {0,5}};
		
		//build a prefix array
		int N = A.length;
		int pfe[] = new int[N];

		pfe[0]=1;
		for(int i=1; i<N; i++) {
			if(A[i]%2==0) {
				pfe[i] = pfe[i-1] + 1;
			}
			else {
				pfe[i] = pfe[i-1];
			}
		}
		System.out.println(Arrays.toString(pfe));
		
		//calculate the sum for the queries
		int ans[] = new int[Q.length];
		for(int i=0; i<Q.length; i++) {
			int L=Q[i][0];
			int R=Q[i][1];
			int sum=0;
			if(L==0) {
				sum = pfe[R];
				
			}
			else {
				sum = pfe[R] - pfe[L-1];
			}
			ans[i] = sum;
		}
		
		System.out.println(Arrays.toString(ans));
	}
	

}
