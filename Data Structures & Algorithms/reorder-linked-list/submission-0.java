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
    /*
    1. find middle
    1.5. split
    2. reverse second half 
    combine the both lists
    */
    public void reorderList(ListNode head) {
        // 1
        ListNode slow = head;
        ListNode fast = head;
        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        // 1.5
        ListNode head2 = slow.next;
        slow.next = null;


        // 2
        ListNode prev = null;
        ListNode curr = head2;
        while(curr!=null) {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        head2 = prev;
        

        // 3
        while (head != null && head2 != null) {
            ListNode temp1 = head.next;
            ListNode temp2 = head2.next;
            head.next = head2;
            head = temp1;
            head2.next = head;
            head2 = temp2;
        }
    }
}