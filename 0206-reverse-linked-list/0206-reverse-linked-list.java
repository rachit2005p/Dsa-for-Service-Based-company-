
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode d =null;
        ListNode curr =head;
        ListNode fast =head;
        while(fast!=null){
            fast=curr.next;
            curr.next=d;
            d=curr;
            curr=fast;
        }return d;

    }
}