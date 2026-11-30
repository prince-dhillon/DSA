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
        int lenA = 0;
        int lenB = 0;
        ListNode t1 = headA;
        ListNode t2 = headB;
        while(t1!=null){
            lenA++;
            t1 = t1.next;
        }
        while(t2!=null){
            lenB++;
            t2 = t2.next;
        }

        ListNode a = headA;
        ListNode b = headB;
        if(lenA==lenB){
            while(a!=null && b!=null){
                if(a==b) return a;
                else{
                    a = a.next;
                    b = b.next;
                }
            }
        }
        else if(lenA>lenB){
            int l = lenA-lenB;
            for(int i=0; i<l; i++){
                a = a.next;
            }
            while(a!=null && b!=null){
                if(a==b) return a;
                else{
                    a = a.next;
                    b = b.next;
                }
            }
        }
        else{
            int l = lenB-lenA;
            for(int i=0; i<l; i++){
                b = b.next;
            }
            while(a!=null && b!=null){
                if(a==b) return a;
                else{
                    a = a.next;
                    b = b.next;
                }
            }
        }
        return null;
    }
}