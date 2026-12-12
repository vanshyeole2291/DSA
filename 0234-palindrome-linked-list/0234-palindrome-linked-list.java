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
    public boolean isPalindrome(ListNode head) {
        ListNode mid = getMiddle(head);
        ListNode sec = reverse(mid);
        ListNode first =head;
        while(sec!=null){
            if(first.val != sec.val){
                return false;
            }
            first = first.next;
            sec = sec.next;
        }
        return true;
    }
        private ListNode getMiddle(ListNode head){
            ListNode slow=head;
            ListNode fast = head;
            while(fast!=null && fast.next!=null){
                slow=slow.next;
                fast = fast.next.next;
            }
            return slow;
        }
        private ListNode reverse(ListNode head){
            ListNode prev = null;
            ListNode curr =head;
            while(curr!=null){
                ListNode newnode = curr.next;
                curr.next=prev;
                prev=curr;
                curr= newnode;
            }
            return prev;
        }
}