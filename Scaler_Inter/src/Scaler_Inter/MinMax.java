package Scaler_Inter;

import java.util.*;

public class MinMax {
    public static int solve(ArrayList<Integer> A) {
        // find max element in an array
        int Amin = Collections.min(A);
        int Amax = Collections.max(A);

        int last_min_idx = -1;
        int last_max_idx = -1;
        int curlength = 0, ans=0;
        
        if(Amin == Amax) {
        	return 1;
        }

        for(int idx=0; idx<A.size(); idx++){
            if(A.get(idx) == Amin){
                if(last_max_idx != -1){
                    curlength = last_max_idx - idx + 1;
                    ans = Math.min(ans, curlength);
                }
            } 
            else if(A.get(idx) == Amax){
                if(last_min_idx != -1){
                    curlength = last_min_idx - idx + 1;
                    ans = Math.min(ans, curlength);
                }
            }
        }
        
       return ans;
    }
    
    public static void main(String args[]) {
    	ArrayList<Integer> arr = new ArrayList<Integer>(Arrays.asList(4,4,4,1,4));
        System.out.println(solve(arr));
    }
}
