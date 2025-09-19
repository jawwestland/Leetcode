package Main;

/**
 * https://leetcode.com/problems/palindrome-number/description/
 */

public class PalindromeNumber {

    public static boolean isPalindrome(int x) {

        StringBuffer input = new StringBuffer(String.valueOf(x));

        boolean isPalindrome = false;
        if(x<0){
            return false;
            //warning: 2 is a number, not a char. And weirdly neither intellij nor java warn
        } if(input.length() ==10 && input.charAt(input.length()-1)>'2') return false;

        input.reverse();
        Integer myNumber = x;
        Integer myNumberReverse = Integer.decode(input.toString());

        if (myNumber.compareTo(myNumberReverse) == 0) {
            isPalindrome = true;
        }
        System.out.println("number to check is: " + myNumber + "reverse: " + myNumberReverse);
        return isPalindrome;
    }

    // Constraints:
    //-2^31 <= x <= 2^31 - 1 // this is the range of an int (unsigned)
    // Integer.MAX_VALUE = 2,147,483,647
    public void main() {

        String s1 = "3000000003"; //if the string ends with a digit >2 we cannot fit the reverse value into an int
        boolean isPalin = PalindromeNumber.isPalindrome(3000000003);
        System.out.println(isPalin);
    }

} //m


/**
 * BTW you can use two loops, one grabs the start, one the arse end and they compare start to end
 * until the whole int is consumed
 * in ONE integer
 * out ONE boolean
 * Given an integer x, return true if x is a palindrome, and false otherwise.
 * OK so take the digit at the START and the digit at the END
 * if the same, then take the digit at START+1 and the digit and the END-1
 * STOP when start+x position <= end-x position
 * Not the most elegant as we are duplicating a step for odd numbers but ok I am not asked to be elegant
 * ? so...even numbers are allowed? I guess 11 is then a palindrome? is 1 one?
 * does the Integer reverse method solve this...??? NO number to check is: 123454321reverse: 1908628231
 * Constraints: -2^31 <= x,= 2^31 -1
 */

