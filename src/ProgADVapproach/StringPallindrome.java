package ProgADVapproach;

public class StringPallindrome {
	
	
	public static boolean isPallindrom(String s) {
		
		int left  = 0, right = s.length()-1;
		
		while(left < right) {
			if(!Character.isLetterOrDigit(s.charAt(left))) {
				left++;   // skipping if the letter or digit is not there 
			}else if(!Character.isLetterOrDigit(right)) {
				right--;
			}else if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
				return false;
			}else {
				left++; right--;
			}
		}
		
		return true;
		
	}
	
	public static void main(String[] args) {
		
		String a = "A man, a plan, a canal : panama";

		boolean ans  = StringPallindrome.isPallindrom(a);
		
        // Output the result
        if (ans) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
		
	}

}
