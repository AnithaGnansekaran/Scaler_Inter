package Advance1;

public class MissingPositive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] A = {11, 11, -4, -5, -11, 3, 4, 5, 100};
		int N = A.length;
		int idx = 0;
		
		for(int i=0; i<N; i++) {
			if(A[i]<0) {
				A[i] = N+2;
			}
		}
		
		for(int i=0; i<N; i++) {
			int ele = Math.abs(A[i]);
			if(ele<N) {
				idx = ele-1;
				A[idx] = -1 * Math.abs(A[idx]);
			}
		}
		
		for(int i=0; i<N; i++) {
			if(A[i]>0) {
				System.out.println(i+1);
			}
		}
		
		System.out.println(N+1);

		// TC O(N) ; SC O(1)
	}

}
