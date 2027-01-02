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
    public int len(ListNode head){
        int len = 0;
        ListNode temp = head;
        while(temp!=null){
            len++;
            temp = temp.next;
        }
        return len;
    }
    public ListNode[] splitListToParts(ListNode head, int k) {
        int len = 1;
        ListNode ans[] = new ListNode[k];
        int n = len(head);
        ListNode t = head;
        int size = n / k;
        int idx = 0;
        int extra = n % k;
        while(t!=null){
            int s = size;
            if(extra>0) s++;
            if(len==1) ans[idx++] = t;
            if(len==s){
                len = 1;
                ListNode a = t.next;
                t.next = null;
                t = a;
                extra--;
            }
            else{
                len++;
                t = t.next;
            }
        }
        return ans;
    }
}