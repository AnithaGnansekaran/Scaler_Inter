package Scaler_Inter;

public class SlidingWindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int A[] = {1,2,3,4,5,6,7};
//		int N = A.length;
//		int K = 3;
//		
//		int s=0, e=K-1;  // TC = O(N-K+1) , SC = O(1)
//		while(e<N) {
//			System.out.println("s=" +  s + " e="  +  e);
//			s++;
//			e++;
//		}
//		
		int [] A = {-3,4,-2,5,3,-2,8,2,-1,4};
		int N = A.length;
		int k = 5;
		int maxsum = Integer.MIN_VALUE;
		int s=0, e=k-1;
		int sum = 0;
		
		for(int i=s; i<=e; i++) {
			sum = A[i] + sum;
		}
		
		maxsum = Math.max(maxsum, sum);
		s++;
		e++;
		
		while(e<N) {
			sum = sum + A[e] - A[s-1];
			maxsum = Math.max(maxsum, sum);
			s++;
			e++;
		}
		
		System.out.println(maxsum);

	}

}
