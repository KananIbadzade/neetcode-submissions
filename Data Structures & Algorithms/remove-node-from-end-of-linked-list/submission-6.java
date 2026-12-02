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
    ex: n=2

dummy -> 1 -> 2 -> null.    
1.                  2.  


    int a = 0;
    while (a<n && pt2 != null){
        pt2 = pt2.next;
        a++
    }

    while (pt2!=null) {
        pt1 = pt1.next;
        pt2 = pt2.next;
    } 

    pt1.next = pt1.next.next;


    */
    public ListNode removeNthFromEnd(ListNode head, int n) {
    if (head.next == null && n==1) {
        head = null;
        return head;
    }
    ListNode dummy = new ListNode(0);
    dummy.next = head;
    ListNode node = dummy;

    ListNode pt1 = dummy;
    ListNode pt2 = head;
    int a = 0;
    while (a<n && pt2 != null){
        pt2 = pt2.next;
        a++;
    }


    while (pt2!=null) {
        pt1 = pt1.next;
        pt2 = pt2.next;
    } 

    pt1.next = pt1.next.next;

    return dummy.next;
    }
}
