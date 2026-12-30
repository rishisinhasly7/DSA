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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        int count = 1;
         ListNode prev = null;
         ListNode curr = head;
        while(curr != null && count < left){
           prev = curr;
           curr = curr.next;
           count++;
        }
        ListNode t = solve(curr, count, right);
        if(prev != null ){  
            prev.next = t;
        }else{
            return t;
        }
        return head;
    }

    ListNode solve(ListNode curr  ,int count , int right){
        ListNode dummy = null;
        ListNode head2 = null;
        while(curr != null && count <= right){
            if(head2 == null) head2 = curr;
            ListNode temp =  curr.next;
            curr.next = dummy;
            dummy = curr;
            curr = temp;
            count++;
        }
        if(head2 != null) head2.next = curr;
        return dummy;
    }
}
