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
    private ListNode head = null;
    private ListNode tail = null;

    private ListNode append(ListNode node) {
        if (head == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        return node.next;
    }
    
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                list1 = append(list1);
            } else {
                list2 = append(list2);
            }
        }
        while (list1 != null) {
            list1 = append(list1);
        }
        while (list2 != null) {
            list2 = append(list2);
        }
        return head;
    }
}