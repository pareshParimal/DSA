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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) {
            return list2;
        }

        if (list2 == null) {
            return list1;
        }

        ListNode head = null;
        ListNode list = null;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                ListNode node = new ListNode(list1.val);
                if (head != null) {
                    head.next = node;
                }
                head = node;
                list1 = list1.next;
                if (list == null) {
                    list = head;
                }
            } else {
                ListNode node = new ListNode(list2.val);
                if (head != null) {
                    head.next = node;
                }
                head = node;
                list2 = list2.next;
                if (list == null) {
                    list = head;
                }
            }
        }

        if (list1 == null && list2 == null) {
            return list;
        } else if (list2 == null) {
            head.next = list1;
        } else {
            head.next = list2;
        }
        return list;
    }
}