package javasol;

import java.util.ArrayList;
import java.util.List;

public class ListNode {
  public int val;
  public ListNode next;

  public ListNode() {
  }

  public ListNode(int val) {
    this.val = val;
  }

  public ListNode(int val, ListNode next) {
    this.val = val;
    this.next = next;
  }

  public static ListNode of(int... vals) {

    ListNode dummy = new ListNode(-1);
    ListNode cur = dummy;
    for (int v : vals) {
      cur.next = new ListNode(v);

      cur = cur.next;
    }
    return dummy.next;
  }

  @Override
  public String toString() {
    List<Integer> res = new ArrayList<>();

    for (ListNode curr = this; curr != null; curr = curr.next) {

      res.add(curr.val);

    }

    return res.toString();
  }
}
