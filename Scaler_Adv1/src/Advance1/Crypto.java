package Advance1;

public class Crypto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] A = {-2, 3, 4, -1, 5, -10, 7};
		int N = A.length;
		int sum = 0, ans = Integer.MIN_VALUE;
		
		// get the maxsum of subarray (Kadane's algorithm)
		for(int i=0; i<N; i++) {
			sum += A[i];
			if(sum > ans) {
				ans =sum;
			}
			if(sum<0) {
				sum = 0;
			}
		}
		
		// how to get the subarray - HW
		
		
	}

}
