class Solution {
  public long maxProduct(int[] nums) {
    long max1 = 0, max2 = 0;

    for (int n : nums) {
      long a = Math.abs(n);
      if (max1 < a) {
        max2 = max1;
        max1 = a;
      } else if (max2 < a) {
        max2 = a;
      }
    }

    return max1 * max2 * 100000L;
  }

  public static void main(String[] args) {

    Solution sol = new Solution();

    // int[] nums = new int[] { -5, 7, 0 };
    // int[] nums = new int[] { -4, -2, -1, -3 };
    int[] nums = new int[] { 0, 10, 0 };

    long result = sol.maxProduct(nums);
    System.out.println(result);
  }
}
