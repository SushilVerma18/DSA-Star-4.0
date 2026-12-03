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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode res = null;

        for(ListNode head : lists){
            res = mergeTwoList(res,head);
        }
        return res;
    }

    public ListNode mergeTwoList(ListNode a , ListNode b){
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while(a!=null && b!=null){
            if(a.val <= b.val){
                tail.next = a;
                a = a.next;
            }
            else{
                tail.next = b;
                b = b.next;
            }

            tail = tail.next;
            
        }

        tail.next = (a != null) ? a : b;

        return dummy.next;
    }
}