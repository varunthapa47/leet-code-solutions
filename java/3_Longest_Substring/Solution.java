import java.util.HashSet;
import java.util.Set;

class Solution {
  public int lengthOfLongestSubstring(String s) {
    Set<Character> chSet = new HashSet<>();

    char[] chArr = s.toCharArray();

    int i = 0, max = 0;

    for (int j = 0; j < chArr.length; j++) {

      while (chSet.contains(chArr[j])) {
        chSet.remove(chArr[i]);
        i++;
      }
      chSet.add(chArr[j]);
      max = Math.max(max, j - i + 1);
    }

    return max;

  }

  public static void main(String[] args) {

    Solution sol = new Solution();

    int result1 = sol.lengthOfLongestSubstring("abcabca");
    int result2 = sol.lengthOfLongestSubstring("bbbbb");
    int result3 = sol.lengthOfLongestSubstring("pwwkew");

    System.out.println(result1);
    System.out.println(result2);
    System.out.println(result3);
  }
}
