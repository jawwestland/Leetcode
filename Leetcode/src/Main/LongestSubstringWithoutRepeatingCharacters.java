
//** https://leetcode.com/problems/longest-substring-without-repeating-characters/

public int lengthOfLongestSubstring(String s) {
    int counter = -1;
    int counterTemp = -1;
    int finalcountdown = -1;

    for (int stringpos = 0; stringpos < s.length() - 1; stringpos++) {
        counterTemp = 1;
        char start = s.charAt(stringpos);
        char next = s.charAt(stringpos + 1);

        if (start != next) counterTemp++;

        System.out.println("at position: " + stringpos + "startchar: " + start + " nextchar: " + next + " countertemp: " + counterTemp + " counter" + counter);
        if (start == next) {
            //compare old and new counter
            if (counterTemp > counter) counter = counterTemp;
        }
    }
    finalcountdown = Math.max(counterTemp, counter);
    return finalcountdown;
}

public void main() {
    System.out.println(lengthOfLongestSubstring("pwwkew"));
}

/*
 0 <= s.length <= 5 * 104
 s consists of English letters, digits, symbols and spaces.
  walk the string from left to right
  init: we just store the first character
  init: we have TWO data collections. One to start with, then the second one.
  IF the second one is bigger than the first one, first one is second one. Start a new second one.
  and keep walking until the string is all done.
  * hmm actually maybe one is enough, we can use a counter? and store just the string char positions
  like if CounterTwo > CounterOne then overwrite position storage of counterOne
  once we are all done...we clean up and return
  IF next character, not is previous character, then store the next one too
  If we have two characters in a row...
  STOP the store
 */