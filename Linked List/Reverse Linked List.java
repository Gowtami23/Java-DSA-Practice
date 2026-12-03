class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode curnt=head;
        ListNode prev=null;
        while(curnt!=null){
            ListNode next=curnt.next;
            curnt.next=prev;
            prev=curnt;
            curnt=next;
        }
        return prev;
    }
}