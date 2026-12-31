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
        ListNode prev = head;
        ListNode front = head;
        int count = 0;
        while(count < n){
            front = front.next;
            count ++;
        }

        while(front != null && front.next != null){
            prev = prev.next;
            front = front.next;
        }

        if(front == null){
            return head.next;
        }else{
            prev.next = prev.next.next;
        }
        
        return head;
    }
}
