package Scaler_Inter;

public class Palindrome {
	
	public static int expand(String s, int si, int ei) {
		while(si>=0 && ei<s.length() && s.charAt(si) == s.charAt(ei)) {
			si--;
			ei++;
		}
		
		return ei-si-1;
		
	}
	public static void main(String args[]) {
		String str = "anamadamookw";
//		int maxlen = 0;
//	
//		for(int i=0; i<str.length(); i++) {
//			int f1 = expand(str, i, i);
//			int f2 = expand(str, i, i+1);
//			maxlen = Math.max(maxlen, Math.max(f1,f2));
//		}
//		
//		System.out.println(maxlen);
		
//		int si = 3, ei = 8;
//		while(si<ei) {
//			if(str.charAt(si)!=str.charAt(ei)) {
//				System.out.print(false);
//			}
//			si++;
//			ei--;
//		}
//		System.out.println(true);
		
		char ans[] = new char[str.length()];
		for(int i=0; i<str.length(); i++) {
			char ch = str.charAt(i);
			if(ch>='a' && str.charAt(i)<='z') {
				ans[i] = (char) (ch-'a'+'A');
			}
			else if(ch>='a' && str.charAt(i)<='z') {
				ans[i] = (char) (ch-'A'+'a');
			}
		}
		
		System.out.println(new String(ans));
	}
}
