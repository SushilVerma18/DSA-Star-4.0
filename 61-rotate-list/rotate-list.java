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

    public ListNode reverse(ListNode list) {
        ListNode prev = null;
        ListNode curr = list;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Calculate length
        int n = 0;
        ListNode temp = head;

        while (temp != null) {
            n++;
            temp = temp.next;
        }

        k = k % n;

        if (k == 0) {
            return head;
        }

        // Step 1: Reverse whole list
        ListNode wholeRev = reverse(head);

        // Step 2: Reverse first k nodes
        ListNode firstHalf = wholeRev;
        temp = firstHalf;

        int i = 1;
        while (i < k) {
            temp = temp.next;
            i++;
        }

        // Separate first and second half
        ListNode secondHalf = temp.next;
        temp.next = null;

        // Step 3: Reverse both halves
        ListNode ans = reverse(firstHalf);
        ListNode sec = reverse(secondHalf);

        // Step 4: Merge both halves
        temp = ans;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = sec;

        return ans;
    }
}