class Solution {
    public ListNode swapPairs(ListNode head) {
        if(head==null || head.next==null) return head;

        ListNode dummy = new ListNode(-1);

        ListNode t1 = head;
        ListNode t = t1;

        ListNode t2 = head.next;
        ListNode x = t2;

        while(t1.next!=null && t2.next!=null){
            t1.next = t2.next;
            t1 = t1.next;

            if(t1.next!=null){
                t2.next = t1.next;
                t2 = t2.next;
            }
        }

        // Terminate both lists
        t1.next = null;
        t2.next = null;

        ListNode tt1 = t;
        ListNode tt2 = x;
        ListNode k = dummy;

        while(tt1!=null && tt2!=null){
            k.next = tt2;
            tt2 = tt2.next;
            k = k.next;

            k.next = tt1;
            tt1 = tt1.next;
            k = k.next;
        }

        if(tt1==null) k.next = tt2;
        if(tt2==null) k.next = tt1;

        return dummy.next;
    }
}