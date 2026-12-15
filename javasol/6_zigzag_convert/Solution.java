import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Solution {
  public String convert(String s, int numRows) {

    if (numRows == 1 || numRows >= s.length())
      return s;

    List<List<Character>> res = new ArrayList<>();

    for (int i = 0; i < numRows; i++) {
      res.add(new ArrayList<>());
    }

    int row = 0;
    int direction = 1;

    for (char c : s.toCharArray()) {

      res.get(row).add(c);

      if (row == 0) {
        direction = 1;
      } else if (row == numRows - 1) {
        direction = -1;
      }

      row += direction;
    }

    return res.stream().flatMap(List::stream).map(String::valueOf).collect(Collectors.joining());

  }

  public static void main(String[] args) {

    Solution sol = new Solution();

    String s = "PAYPALISHIRING";
    int numRows = 3;

    String result = sol.convert(s, numRows);

    System.out.println(result);
  }

}
