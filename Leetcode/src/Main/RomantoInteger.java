package Main;

import java.util.Hashtable;

public class RomantoInteger {

    public static int romanToInt(String s) {

        Hashtable<String, Integer> romannumeralsToInts
                = new Hashtable<String, Integer>();
        romannumeralsToInts.put("I", 1);
        romannumeralsToInts.put("V", 5);
        romannumeralsToInts.put("X", 10);
        romannumeralsToInts.put("L", 50);
        romannumeralsToInts.put("C", 100);
        romannumeralsToInts.put("D", 500);
        romannumeralsToInts.put("M", 1000);
        romannumeralsToInts.put("IV", 4);
        romannumeralsToInts.put("IX", 9);
        romannumeralsToInts.put("XL", 40);
        romannumeralsToInts.put("XC", 90);
        romannumeralsToInts.put("CD", 400);
        romannumeralsToInts.put("CM", 900);

        int romanToInt = 0;
        int tempint = 0;
        int offset = 1;
        StringBuffer romans = new StringBuffer();

        /** so we check if TWO chars combined (at start position and position after)
         * exist in our Hashtable
         * if so, we have those special numerals, get the result and assign
         * if not...ok, we get the mapped value of just the 1st character
         *
         */
        for (int input = 0; input < s.length(); input+=offset) {

            System.out.println("we are at the loop counter value: " + input + "length: " + s.length());

            romans.setLength(0);
            romans.append((s.charAt(input)));
            if(input + 1 < s.length()) romans.append((s.charAt(input + 1)));

            System.out.println("ok romans is all set: " + romans.toString() + romans.length()+ "input: " + input);

            if (romans.length() == 2 && romannumeralsToInts.containsKey(romans.toString())) {
                    tempint = romannumeralsToInts.get(romans.toString());
                    System.out.println("we are in the two char loop: " + tempint + romans.length());
                    romanToInt += tempint;
                    offset=2;
            }
            else {
                //d'oh didn't reset the string I check on ffs
                romans.setLength(0);
                romans.append((s.charAt(input)));
                if (romannumeralsToInts.containsKey(romans.toString())) {

                    tempint = romannumeralsToInts.get(romans.toString());
                    offset = 1;
                    System.out.println("we are in the single value loop: " + tempint);
                    romanToInt += tempint;
                }
            }
        }
        return romanToInt;
    }

    static void main() {
        String s = "III";
        String s2 = "LVIII";
        String s3 = "MCMXCIV";
        System.out.println("my final result: " + RomantoInteger.romanToInt(s3));
    } // main

}//met
/**
 * so we have a lookup table for roman numerals from 1 to 1000
 * roman key, int value
 * numbers that STARTWITH a 4 or a 9 are not made by 4xvalue or 9xvalue but by 5xvalue-1xvalue
 * I can be placed before V (5) and X (10) to make 4 and 9. IV and IX
 * X can be placed before L (50) and C (100) to make 40 and 90. XL and XC
 * C can be placed before D (500) and M (1000) to make 400 and 900. CD and CM
 * you read BIGGEST to smallest.
 * so, if a SMALLER number follows a bigger number,
 * we have one of those "read the next character, it will be a 4 or 9 sequence"
 * Input: s = "MCMXCIV"
 * Output: 1994
 * Explanation: M = 1000, CM = 900, XC = 90 and IV = 4.
 * Can handle that by going "back"
 * like you read the length of the string
 * get the first character if it's say 50 and the roman string length is > 2 then we have the substraction characters
 * NO!!!!! See MDCLXVI which is 1666...
 * if you see M at position 1 then the character at position 2 has position <5 in our lookup
 * then read character 5 AND 4 and check if it's a case of
 * 1 <= s.length <= 15
 * s contains only the characters ('I', 'V', 'X', 'L', 'C', 'D', 'M').
 * It is guaranteed that s is a valid roman numeral in the range [1, 3999].
 */