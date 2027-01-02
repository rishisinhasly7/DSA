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
        if(head == null || head.next == null) return head;
         k = k % findLength(head);
        int count = 0;
        ListNode curr = head;
        ListNode start = curr;
        while(count != k){
            start = curr;
            ListNode prev = null;
            while(curr != null && curr.next != null){
                prev = curr;
                curr = curr.next;
            }
            if(prev != null)prev.next = null;
            if(curr != null)curr.next = start;
            count++;
        }
        return curr;
    }
    int findLength(ListNode head){
        int length = 0;
        while(head != null){
            head = head.next;
            length++;
        }
        return length;
    }
}