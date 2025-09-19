package Main;

import java.util.Arrays;

public class LongestPalindromicSubstring {

    static StringBuilder results = new StringBuilder();

    public static boolean checkSubstringForPalindrome (StringBuffer in) {

        char[] temp = new char[in.length()-1];
        for(int i=0 ; i <in.length() ; i++) {
            char left = in.charAt(i);
            char right = in.charAt(in.length() - (i + 1));
            int rightPosition = (in.length() - (i + 1));

            if (i<= rightPosition && rightPosition !=0) {
                //System.out.println("we are at position in reverseit loop: " + i + "left: " + left + " rightposition: " + rightPosition + " right: " + right);
                //ok do we have a match?
                if(left!=right){
                    //System.out.println("writing to the char array");
                    //there is a problem still... the "middle" ones are being dropped
                    return false;
                }
            }
        }
        return true;
    }

    public static String longestPalindrome(String s) {

        StringBuffer temp = new StringBuffer();

        for(int i=0 ; i <s.length() ; i++) {

            temp.append(s.charAt(i));
            if(checkSubstringForPalindrome(temp)) {
                System.out.println("results out: " + results.toString());
            }

        }
        return results.toString();
        }

   void main() {


        String e1 = "babad"; // hm i get bb back
        String e2 = "cbbd";
        String e3 = "aaaaaaa";
        String e4 = "zzzazzz"; // returned result: [z, z, z, z]
        String e5 = "zzzaazz"; //nope
        String e6 = "aaaaaazaa"; //nope
        String e7 = "bb";
        String e8 = "abcdeefg"; //huh i get bb back? how is that possible?
        String e9 = "ab";

        System.out.println("returned result: " + longestPalindrome(e8) + " input: " + e8);
        //System.out.println(reverseIt(new StringBuffer(e3)) + " input: " + e3);
    }

}
