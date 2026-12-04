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
    public ListNode reverseKGroup(ListNode head, int k) {

        if(head == null || head.next == null) return head;

        Stack<Integer> st = new Stack<>();
        ListNode ans = new ListNode(0);

        ListNode temp = ans;

        

        while(head != null){
            int i = 0;
            while(i < k && head != null){
                st.push(head.val);
                head = head.next;
                i++;
            }

            if(i < k) Collections.reverse(st);

            while(!st.isEmpty()){
                temp.next = new ListNode(st.pop());
                temp = temp.next;
            }
        }

        return ans.next;
 
    }
}