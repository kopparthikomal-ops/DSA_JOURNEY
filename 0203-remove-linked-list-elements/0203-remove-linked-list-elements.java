class Solution {
    public ListNode removeElements(ListNode head, int val) {
    if(head == null){
        return head;
    }
    while(head != null && head.val == val){
        head = head.next;
    }
    if(head == null){
        return null;
    }
    ListNode temp = head.next;
    ListNode prev = head;
    while(temp != null){
        if(temp.val == val){
            prev.next = temp.next;
        }
        else{
            prev = temp;
        }
        temp = temp.next;
    }
    return head;
    }
}