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
    public ListNode rotateRight(ListNode head, int k) {
       if(head==null || head.next== null || k==0){
        return head;
       }

       int c=1;
       ListNode tail =head;
       while(tail.next!=null){
        c++;
        tail = tail.next;
       }

       k%=c;
       if(k==0){
        return head;
       }

       tail.next =head;
       int s =c-k;
       while(s>0){
        tail = tail.next;
        s--;
       }
       ListNode newnode = tail.next;
       tail.next =null;
       return newnode;
    }
}