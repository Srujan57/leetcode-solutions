class Solution {
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        
        ListNode prev = null;
        ListNode curr = slow;
        while (curr != null) {
            ListNode saved = curr.next;
            curr.next = prev;
            prev = curr;
            curr = saved;
        }

        
        ListNode first = head;
        ListNode second = prev;
        while (second.next != null) {
            ListNode savedFirst = first.next;
            ListNode savedSecond = second.next;

            first.next = second;
            second.next = savedFirst;

            first = savedFirst;
            second = savedSecond;
        }
    }
}
