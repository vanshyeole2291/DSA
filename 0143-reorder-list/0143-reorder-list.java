class Solution {

    public void reorderList(ListNode head) {

        if (head == null || head.next == null) {
            return;
        }

        // Step 1: Find middle
        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Split
        ListNode second = slow.next;
        slow.next = null;

        // Step 3: Reverse second half
        ListNode prev = null;
        ListNode curr = second;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // Step 4: Merge alternately
        ListNode f = head;
        ListNode s = prev;

        while (s != null) {

            ListNode next1 = f.next;
            ListNode next2 = s.next;

            f.next = s;
            s.next = next1;

            f = next1;
            s = next2;
        }
    }
}