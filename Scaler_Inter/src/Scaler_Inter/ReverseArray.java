package Scaler_Inter;

import java.util.Arrays;

public class ReverseArray {
	public static void main(String args[]) {
		int[] arr = {1,2,3,4,5};
		
//		//brute force method
//		for(int i=arr.length-1;i>=0; i--) {
//			System.out.print(arr[i]);
//		}
		
		//swap elements
//		int i=0, j=arr.length-1;
//		int i=1, j=arr.length-2;
//		int temp;
//		
//		while(i<j) {
//			temp = arr[j];
//			arr[j] = arr[i];
//			arr[i] = temp;
//			i++;
//			j--;
//		}
//		
	    System.out.println(Arrays.toString(arr));
	
		// Array rotation
		int N = arr.length;
		int B = 1;
		int R = B%N;
		int[] ans = new int[N];
		
		//add to be rotated elements
		for(int k=0; k<R; k++) {
			ans[k] = arr[N-R+k];
		}
	
		//add the remaining elements
		for(int k=R; k<N; k++) {
			ans[k] = arr[k-R];
		}
		
		System.out.println(Arrays.toString(ans));
	}

}
