package Scaler_Inter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class MinMaxPrac {
	public static int findSubArrayMinMax(ArrayList<Integer> A) {
		int Amin = Collections.min(A);
		int Amax = Collections.max(A);
		System.out.println(Amax);
		System.out.println(Amin);
		
		int N = A.size();
		int ans = Integer.MAX_VALUE;
		
		int last_min_index = -1;
		int last_max_index = -1;
		
		if(Amax == Amin) {
			return 1;
		}
				
		for(int i=N-1; i>=0; i--) {
			if(A.get(i)==Amax) {
				if(last_min_index!=-1) {
					ans = Math.min(ans, last_min_index-i+1);
				}
				last_max_index=i;
			}
			if(A.get(i)==Amin) {
				if(last_max_index!=-1) {
					ans = Math.min(ans, last_max_index-i+1);
				}
				last_min_index=i;
			}
		}
		System.out.println(ans);
		
		return ans;
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> arr = new ArrayList<Integer>(Arrays.asList(1,4,6,2,5,1,5,4,6,2,2));
		findSubArrayMinMax(arr);
	}

}
