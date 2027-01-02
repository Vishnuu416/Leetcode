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
     ListNode temp = head;
     int count =1;
     while(temp.next!=null)
     {
        temp = temp.next;
        count++;

     }
     if(count==n)
     {
        return head.next;
     }
     ListNode dummy = head;
     int tracker =1;
     while(tracker<(count-n))
     {
        dummy = dummy.next;
        tracker++;
     }
     dummy.next = dummy.next.next;
     return head;
    }
}