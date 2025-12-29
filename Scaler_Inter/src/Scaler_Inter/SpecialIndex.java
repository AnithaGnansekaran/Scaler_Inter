package Scaler_Inter;

import java.util.Arrays;

public class SpecialIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int A[] = {4,3,2,7,6,-2};
		int N = A.length;
		
		//create odd and even prefix arrays
		int pfe[] = new int[N];
		int pfo[] = new int[N];
		
		pfe[0] = A[0];
		pfo[0] = 0;
		for(int i=1; i<N; i++) {
			if(i%2==0) {
				pfe[i] = pfe[i-1] + A[i];
				pfo[i] = pfo[i-1];						
			}
			else {
				pfo[i] = pfo[i-1] + A[i];
				pfe[i] = pfe[i-1];			
			}
		}
		System.out.println(Arrays.toString(pfo));
		System.out.println(Arrays.toString(pfe));
		
		//find the special index
		int sum_e=0, sum_o=0;
		int cnt=0;
		for(int i=0; i<N; i++) {
			if(i==0) {
				sum_e = pfe[N-1] - pfe[i];
				sum_o = pfo[N-1] - pfo[i];
			}
			else {
				sum_e = pfe[i-1] + pfo[N-1] - pfo[i];
				sum_o = pfo[i-1] + pfe[N-1] - pfe[i];
			}
			
			if(sum_e == sum_o) {
				cnt++;
			}
		}

		System.out.println(cnt);

	}

}
