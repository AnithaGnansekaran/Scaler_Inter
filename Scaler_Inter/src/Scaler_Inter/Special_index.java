package Scaler_Inter;

import java.util.*;

public class Special_index{
	public static void main(String args[]) {
		int A[] = {4,3,2,7,6,-2};
		int N = A.length;	
		//create pfo & pfe arrays
		int pfo[] = new int[N];
		int pfe[] = new int[N];
		
		pfo[0] = 0;
		pfe[0] = A[0];
		
		//pfo array
		for(int i=1; i<N; i++) {
			if(i%2 == 0) {
				pfo[i] = pfo[i-1];
			}
			else {
				pfo[i] = pfo[i-1] + A[i];
			}
		}
		
		//pfe array
		for(int i=1; i<N; i++) {
			if(i%2==0) {
				pfe[i] = pfe[i-1] + A[i];
			}
			else {
				pfe[i] = pfe[i-1];
			}
		}
		
		System.out.println(Arrays.toString(pfo));
		System.out.println(Arrays.toString(pfe));
			
		//special index
		
		int sum_e=0, sum_o=0, cnt = 0;
		
		
		for(int i=0; i<N; i++){
			if(i==0){
				sum_e = pfo[N-1] - pfo[i];
				sum_o = pfe[N-1] - pfe[i];
			}
			else if(i==N-1){
				sum_e = pfe[N-1];
				sum_o = pfo[N-1];
			}
			else {
				sum_e = pfe[i-1] + pfo[N-1] - pfo[i];
				sum_o = pfo[i-1] + pfe[N-1] - pfe[i];
			}
			
			if(sum_e==sum_o) {
				System.out.println(sum_e + "  " + sum_o);
				cnt++;
			}
			 
		}
		
		System.out.println(cnt);
	}
}