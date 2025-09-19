package Main;

public class LongestPalindromicSubstring {

    public static boolean isPalindrome(String s) {
        /**
         * java itself will not allow an x that is not an int.
         * of course exception handling is needed irl
         */

        int start = 0;
        int end = s.length() - 1;

        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static boolean isStringValid(String s) {

        //failed the leetcode constraint
        // testing for only english characters (whatever that means) out of scope
        return !s.isEmpty() && s.length() < (5 * 104);

    }

    public static String longestPalindrome(String s) {

        String longestPalindrome = "";

        // if s length is 1 it is a palindrome so we are done here and return
        //this could be optimized we are doing unnecessary passes in our loop
        // so substring is ... 0 to end-1 automatically...
        // this could be a while or optimized otherway
        // we do too many passes
        //or use a while?
        // string calls are expensive...

        for (int startindex = 0; startindex < s.length(); startindex++) {
            for (int endindex = startindex + 1; endindex <= s.length(); endindex++) {
                String substring = s.substring(startindex, endindex);
                if (isPalindrome(substring) && substring.length() > longestPalindrome.length())
                    longestPalindrome = substring;
                }
            }
        return longestPalindrome;

    }

    void main() {

        String[] happyTestValues = new String[]{
                "c",
                "abcabcbb",
                "bbbbb",
                "pwwkew",
                "babad",
                "cbbd"
                , "aaaaaaa"
                , "zzzazzz"
                , "zzzaazz"
                , "aaaaaazaa"
                , "bb"
                , "%hello%"
                , "abcdeefg"
        };

        String[] unhappyTestValues = new String[]{
                "abc"
                , "ab"
                , ""
        };

        for (String myTestValue : happyTestValues)
            System.out.println("happy paths: " + LongestPalindromicSubstring.longestPalindrome(myTestValue));

        for (String myTestValue : unhappyTestValues)
            System.out.println("unhappy paths: " + LongestPalindromicSubstring.longestPalindrome(myTestValue));
    }//main
} // class
