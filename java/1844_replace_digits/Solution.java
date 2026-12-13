
class Solution {

  private char shift(char c, int x) {

    return (char) (c + x);
  }

  public String replaceDigits(String s) {

    char[] ch = s.toCharArray();

    for (int i = 1; i < ch.length; i = i + 2) {
      char c = ch[i - 1];
      int x = ch[i] - '0';

      ch[i] = shift(c, x);
    }

    return String.valueOf(ch);

  }

  public static void main(String[] args) {

    Solution sol = new Solution();
    String s = "a1c1e1";
    // String s = "a1b2c3d4e";
    String result = sol.replaceDigits(s);

    System.out.println(result);
  }
}
