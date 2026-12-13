import java.util.ArrayList;
import java.util.List;

class Solution {
  //
  // Time Complexity is 0(m+n)
  public double findMedianSortedArrays1(int[] nums1, int[] nums2) {

    List<Integer> m = new ArrayList<>();

    int i = 0, j = 0;

    while (i < nums1.length && j < nums2.length) {

      m.add(nums1[i] < nums2[j] ? nums1[i++] : nums2[j++]);

    }

    while (i < nums1.length)
      m.add(nums1[i++]);
    while (j < nums2.length)
      m.add(nums2[j++]);

    int mid = m.size() / 2;

    if (m.size() % 2 == 0)
      return (m.get(mid) + m.get(mid - 1)) / 2.0;

    return m.get(mid);

  }

  // Time Complexity O(log(min(n)))
  public double findMedianSortedArrays2(int[] nums1, int[] nums2) {

    if (nums1.length > nums2.length)
      return findMedianSortedArrays2(nums2, nums1);

    int m = nums1.length, n = nums2.length;
    int low = 0, high = m;
    int half = (m + n + 1) / 2;

    while (low <= high) {
      int mid1 = (low + high) / 2;
      int mid2 = half - mid1;

      int l1 = (mid1 > 0) ? nums1[mid1 - 1] : Integer.MIN_VALUE;
      int r1 = (mid1 < m) ? nums1[mid1] : Integer.MAX_VALUE;
      int l2 = (mid2 > 0) ? nums2[mid2 - 1] : Integer.MIN_VALUE;
      int r2 = (mid2 < n) ? nums2[mid2] : Integer.MAX_VALUE;

      if (l1 <= r2 && l2 <= r1) {

        if ((m + n) % 2 != 0) {

          return Math.max(l1, l2);
        }

        return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
      } else if (l1 > r2) {
        high = mid1 - 1;
      } else {
        low = mid1 + 1;
      }

    }
    return 0.0;

  }

  public static void main(String[] args) {

    Solution sol = new Solution();

    // exp 1
    int[] nums1 = new int[] { 1, 3 };
    int[] nums2 = new int[] { 2 };

    // double result = sol.findMedianSortedArrays1(nums1, nums2);
    double result = sol.findMedianSortedArrays2(nums1, nums2);
    System.out.println(result);
    // exp2
    nums1 = new int[] { 1, 2 };
    nums2 = new int[] { 3, 4 };

    // result = sol.findMedianSortedArrays1(nums1, nums2);
    result = sol.findMedianSortedArrays2(nums1, nums2);
    System.out.println(result);
  }
}
