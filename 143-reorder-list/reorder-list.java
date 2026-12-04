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
    public void reorderList(ListNode head) {
        // finding middle
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode middle = slow;

        // reversing second half

        ListNode prev = null;
        ListNode curr = middle.next;
        middle.next = null;
        

        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        //reordering
        ListNode temp = head;

        while(temp != null && prev != null){
            ListNode next = temp.next;
            ListNode next2 = prev.next;
            temp.next = prev;
            prev.next = next;
            temp = next;
            prev = next2;
        }     

    }
}