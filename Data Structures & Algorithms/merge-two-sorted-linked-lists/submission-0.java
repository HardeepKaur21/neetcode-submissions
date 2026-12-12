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
        ListNode curr1 = list1;
        ListNode curr2 = list2;
        ListNode head = null, tail = null;

        if(list1 == null){
            return list2;
        }

        if(list2==null){
            return list1;
        }

        while (curr1 != null && curr2 != null) {
            if (head == null && curr1.val <= curr2.val) {
                head = curr1;
                tail = curr1;
                curr1 = curr1.next;

            } else if (head == null && curr1.val >= curr2.val) {
                head = curr2;
                tail = curr2;
                curr2 = curr2.next;
            } else if (curr1.val <= curr2.val && head != null) {
                tail.next = curr1;
                curr1 = curr1.next;
                tail = tail.next;
            } else if (curr1.val >= curr2.val && head != null) {
                tail.next = curr2;
                curr2 = curr2.next;
                tail = tail.next;
            }
        }

        if (curr1 == null) {
            tail.next = curr2;
        } else if (curr2 == null) {
            tail.next = curr1;
        }

        return head;
    }
}