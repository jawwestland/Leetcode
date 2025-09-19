package Main;

//https://leetcode.com/problems/longest-common-prefix/

public class LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {
        int maxLengthTocheck = 200;
        String shortestString = ""; //should be a stringbuffer cos eeuw

        for (String str : strs) {
            // get the shortest length, no use to waste time
            if (str.length() <= maxLengthTocheck) {
                maxLengthTocheck = str.length();
                shortestString = str; // this is a bit nasty cos strings
            }
        }

        for (int charIndex = 0; charIndex < maxLengthTocheck; charIndex++) {

            for (String str : strs) {
                if (str.charAt(charIndex) != strs[0].charAt(charIndex)) {
                    // if ? A : else B
                    return charIndex == 0 ? "" : str.substring(0, charIndex);
                }
            }
        } // if we get here...found nothing...
        return shortestString;
} //m

public void main() {

    String ok1 = "every";
    String ok2 = "everything";
    String ok3 = "everything";
    String notok1 = "LOLCAPS"; // barf
    String notok2 = ""; // barf

    String[] test_happy = new String[]{ok1, ok2, ok3};
    String[] test_unhappy = new String[]{notok1, notok2};
    System.out.print(longestCommonPrefix(test_unhappy));
}

} //class
/**
 * Documenting the flow
 * Write a function to find the longest common prefix string amongst an array of strings.
 * so pre-fix = start of string only
 * so we can start at char 1, store if there is a match, start at 2, store if there is a match
 * until there is no match. there may not be a match at all
 * lol we have two loops again
 * one for the array
 * one to go through the chars of the strings...
 */

/**
 * Documenting the variables
 * hm so we just store the chars that might between the strings...
 */

/**
 * Documenting the performance
 * kinda hard to say what is faster, comparing both strings fully first
 * or going through the loop first
 * no comparing two strings and doing the whole string first makes no sense
 * as most likely you won't get a long match
 * or maybe that is better?
 * like...storing the longest match found
 * then comparing both strings, and instantly bail if you don't get to the longest match?
 * <p>
 * so there are two ways to do this: consume two whole strings FIRST then go back into the loop of the []
 * consume the loop FIRST and just the first char of two strings first...then go back to the second char
 */

/**
 * Documenting the tests
 * input tests
 * strs[i] consists of only lowercase English letters if it is non-empty.
 * 1
 * so empty arrays are accepted
 * check if array.length > 0
 * input test int[] thevoid = new int[0];
 * 2
 * em but what if we have a "" in the array? because that's going to barf on get.char
 * 1 <= strs.length <= 200
 * so get(string)
 * THEN
 * run check
 * 3
 * check all lowercase...huh...but that's costly? may as well just set to lowercase
 * OR
 * compare and ignore case
 * if (string.startwith(uppercase) then return an empty string "".
 * <p>
 * so we can iterate first through the array with strings, and if any string > 200 return empty string
 * OR
 * we can check this when we fetch a string as we need to iterate through anyway
 * 4
 * not all strings are the same length!
 * so we need to find the SHORTEST string we bail at length 0
 * 0 <= strs[i].length <= 200
 * check for the character set (what even is english in charset?)
 * output tests
 * return success: a string containing the longest prefix
 * return fail: return an empty string "".
 */
