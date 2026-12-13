class Solution {
  public String longestPalindrome(String s) {

    char[] chArr = s.toCharArray();
    String res = "";
    int resLen = 0;

    for (int i = 0; i < chArr.length; i++) {

      // odd case
      int l = i, r = i;
      while (l >= 0 && r < chArr.length && chArr[l] == chArr[r]) {

        if (resLen < (r - l + 1)) {
          res = s.substring(l, r + 1);
          resLen = r - l + 1;
        }
        l--;
        r++;
      }

      // even case
      l = i;
      r = i + 1;
      while (l >= 0 && r < chArr.length && chArr[l] == chArr[r]) {

        if (resLen < (r - l + 1)) {
          res = s.substring(l, r + 1);
          resLen = r - l + 1;
        }
        l--;
        r++;
      }

    }

    return res;
  }

  public static void main(String[] args) {
    Solution sol = new Solution();

    String result = sol.longestPalindrome("babad");
    System.out.println(result);
  }
}
