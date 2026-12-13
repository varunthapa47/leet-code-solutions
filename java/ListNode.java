import java.util.ArrayList;
import java.util.List;

class ListNode {
  int val;
  ListNode next;

  ListNode() {
  }

  ListNode(int val) {
    this.val = val;
  }

  ListNode(int val, ListNode next) {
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
