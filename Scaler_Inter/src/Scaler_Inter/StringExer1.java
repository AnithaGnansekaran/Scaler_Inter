package Scaler_Inter;

public class StringExer1 {

	public static boolean checkPalindrome(String str, int si, int ei) {
		while(si<ei) {
			if(str.charAt(si)!=str.charAt(ei)) {
				return false;
			}
			si++;
			ei--;
		}
		return true;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "anamadamspe";
		int si = 3, ei=7;
		
		System.out.println(checkPalindrome(s,si,ei));
		
		//TC: O(N)
		//SC: O(1)
		
	}

}
