class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;

        }
        ListNode secondHalf= reverse(slow.next);
        ListNode first= head;
        ListNode second= secondHalf;
        boolean result=true;
        while(second!=null){
            if(first.val!=second.val){
                result=false;
                break;
            }
            first=first.next;
            second=second.next;
        }
        slow.next=reverse(secondHalf);
        return result;
    }
    public ListNode reverse(ListNode head){
        ListNode prev=null;
        ListNode current=head;
        while(current!=null){
            ListNode nextNode=current.next;
            current.next=prev;
            prev=current;
            current=nextNode;
        }
        return prev;
    }
}