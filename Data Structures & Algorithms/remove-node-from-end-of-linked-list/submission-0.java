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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head == null) return null;
        
        int len = 0;
        ListNode firstPass = head;
        while(firstPass != null) {
            firstPass = firstPass.next;
            len++;
        }

        int position = len - n; // 0 based
        if(position == 0) {
            return head.next;
        }

        int counter = 0;
        ListNode worm = head;
        while(counter < position - 1) { // we need the index before the nth node from last pos (position - 1)
            worm = worm.next;
            counter++;
        }

        worm.next = worm.next.next;
        return head;
        
    }
}
