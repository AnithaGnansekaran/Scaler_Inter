package Scaler_Inter;

public class StringExer2 {

	public static int expand(String str, int si, int ei) {
		while(si>=0 && ei<str.length() && str.charAt(si)==str.charAt(ei)) {
			si--;
			ei++;
		}
		return ei-si-1; //excluding si & ei =>(si,ei)
	}
	public static int longestPalindrome(String str) {
		int f1=0,f2=0,maxlen = 0;
		for(int i=0; i<str.length()-1; i++) {
			f1 = expand(str, i, i);
			//if(i+1 < str.length()) {
				f2 = expand(str, i, i+1);
			//}
			
			maxlen = Math.max(maxlen,Math.max(f1,f2));
		}
		return maxlen;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "anamadamspe"; 
		
		// Length of the longest palindrome in the string
		System.out.println(longestPalindrome(str));
		

	}

}
