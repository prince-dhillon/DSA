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
    public ListNode partition(ListNode head, int x) {
        ListNode t1 = new ListNode(-1);
        ListNode t2 = new ListNode(-1);
        ListNode t = head;
        ListNode ans = t1;
        ListNode a = t2;
        while(t!=null){
            if(t.val<x){
                t1.next = t;
                t1 = t1.next;
            }
            else if(t.val>=x){
                t2.next = t;
                t2 = t2.next;
            }
            t = t.next;
        }
        t1.next = a.next;
        t2.next = null;
        return ans.next;
        
    }
}