/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseList(ListNode head) {
        Stack<ListNode> stk = new Stack<>();

        while (head != null) {
            stk.push(head);
            head = head.next;
        }
        ListNode node = null;
        ListNode prev = null;
        boolean flag = false;

        while (!stk.isEmpty()) {
            node = stk.pop();
            if (!flag) {
                head = node;
                flag = true;
            }
            if (prev != null) {
                prev.next = node;
            }
            prev = node;
        }
        if (node != null) {
            node.next = null;
        }
        return head;
    }
}
