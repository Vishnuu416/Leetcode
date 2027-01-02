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
//Revise this this uses bit manipulators
class Solution {
    public int getDecimalValue(ListNode head) {
        ListNode temp = head;
        int decimal =0;
        while(temp!=null)
        {
            int bit = temp.val;
            decimal = decimal*2+bit;
            temp = temp.next;

        }
        return decimal;
    }
        
}