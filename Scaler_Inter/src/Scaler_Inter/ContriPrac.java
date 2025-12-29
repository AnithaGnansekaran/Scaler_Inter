package Scaler_Inter;

public class ContriPrac {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] A = {3,2,5};
		int N = A.length;

		int totalsum = 0;
//		for(int s=0; s<N; s++) {
//			int sum = 0;
//			for(int e=s; e<N; e++) {
//				sum = sum + A[e];
//				totalsum = totalsum + sum;
//				System.out.println("array value" + A[e]);
//				System.out.println(sum);
//			}
//		}
//		
//		System.out.println(totalsum);
		
		totalsum=0;
		int contri=0;
		for(int i=0; i<N; i++) {
			contri = A[i]*((i+1)*(N-i));
			totalsum = totalsum + contri;
		}
		
		System.out.println(totalsum);
	}

}
