/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int la = 0;
        int lb = 0;
        ListNode a = headA;
        ListNode b = headB;
        while(a!=null){
            a = a.next;
            la++;
        }
        while(b!=null){
            b = b.next;
            lb++;
        }
        if(la==lb){
            ListNode ta = headA;
            ListNode tb = headB;
            while(ta!=null && tb!=null){
                if(ta==tb) return ta;
                else{
                    ta = ta.next;
                    tb = tb.next;
                }
            }
        }
        else if(lb>la){
            ListNode ta = headA;
            ListNode tb = headB;
            for(int i=0; i<lb-la; i++){
                tb = tb.next;
            }
            while(ta!=null && tb!=null){
                if(ta==tb) return ta;
                else{
                    ta = ta.next;
                    tb = tb.next;
                }
            }
        }
        else{
            ListNode ta = headA;
            ListNode tb = headB;
            for(int i=0; i<la-lb; i++){
                ta = ta.next;
            }
            while(ta!=null && tb!=null){
                if(ta==tb) return ta;
                else{
                    ta = ta.next;
                    tb = tb.next;
                }
            }
        }
        return null;
    }
}