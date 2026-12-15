import javasol.ListNode;

class Solution {
  public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

    ListNode dummy = new ListNode(-1);
    ListNode cursor = dummy;

    int carry = 0;

    while (l1 != null || l2 != null || carry != 0) {

      int sum = carry;

      if (l1 != null) {
        sum += l1.val;
        l1 = l1.next;
      }

      if (l2 != null) {
        sum += l2.val;
        l2 = l2.next;
      }

      carry = sum / 10;

      cursor.next = new ListNode(sum % 10);
      cursor = cursor.next;
    }

    return dummy.next;

  }

  public static void main(String[] args) {

    Solution sol = new Solution();
    ListNode l1 = ListNode.of(9, 9, 9, 9, 9, 9, 9);
    ListNode l2 = ListNode.of(9, 9, 9, 9);

    ListNode result = sol.addTwoNumbers(l1, l2);

    System.out.println(result.toString());
  }
}
