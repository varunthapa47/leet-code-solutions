import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {
  static public int[] twoSum(int[] nums, int target) {

    Map<Integer, Integer> hmap = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {

      int key = target - nums[i];

      if (hmap.containsKey(key)) {
        return new int[] { hmap.get(key), i };
      } else {
        hmap.put(nums[i], i);
      }

    }

    return new int[0];

  }

  public static void main(String[] args) {
    System.out.println(Arrays.toString(twoSum(new int[] { 2, 7, 11, 15 }, 9)));

  }
}
