package Advance1;

public class Crypto_return_subarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 	int[] A = {-2, 3, 4, -1, 5, -10, 7};
		 	int N = A.length;
	        
	        int sum = 0, ans = Integer.MIN_VALUE;
	        int start = 0, end = 0, tempStart = 0;

	        for (int i = 0; i < N; i++) {
	            sum += A[i];

	            if (sum > ans) {
	                ans = sum;
	                start = tempStart; // record starting index
	                end = i;           // record ending index
	            }

	            if (sum < 0) {
	                sum = 0;
	                tempStart = i + 1; // potential new start
	            }
	        }

	        // print result
	        System.out.println("Maximum Subarray Sum = " + ans);
	        System.out.print("Subarray = [ ");
	        for (int i = start; i <= end; i++) {
	            System.out.print(A[i] + " ");
	        }
	        System.out.println("]");

	}

}
