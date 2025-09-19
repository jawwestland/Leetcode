package Main;

/**
 * https://leetcode.com/problems/palindrome-number/description/
 */

public class PalindromeNumber {

    public static boolean isPalindrome(int x) {
        {
            /**
             * Can we do this avoiding using String? Maybe but that's a fun one.
             */
        }
        String numStr = String.valueOf(x);
        //so this bails right away for a negative number..
        char[] in = numStr.toCharArray();

        int start = 0;
        int end = in.length;

        if(in.length==1){
            //yes 0-9 are their own palindromes..
            return true;
        }
        do {
            if(in[start]!=in[end-1]){
                return false;
            }
            start++;
            end--;
        }
        while (start < end);
            return true;
        }

    // Constraints:
    //-2^31 <= x <= 2^31 - 1 // this is the range of an int (unsigned)
    // Integer.MAX_VALUE = 2,147,483,647
    public void main() {

        String s1 = "3000000003"; //if the string ends with a digit >2 we cannot fit the reverse value into an int
        boolean isPalin = PalindromeNumber.isPalindrome(1000021);
        System.out.println(isPalin);
    }

} //m


