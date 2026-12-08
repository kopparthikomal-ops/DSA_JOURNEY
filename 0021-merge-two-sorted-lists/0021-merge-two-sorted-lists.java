class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode h = null;
        ListNode temp = null;
        while(list1 != null && list2 != null){
            if(list1.val < list2.val){
                if(h == null){
                    h = list1;
                    temp = list1;
                }
                else{
                    temp.next = list1;
                    temp = list1;
                }
                list1 = list1.next;
            }
            else{
                if(h == null){
                    h = list2;
                    temp = list2;
                }
                else{
                    temp.next = list2;
                    temp = list2;
                }
                list2 = list2.next;
            }
        }
        if(h == null){
            return list1 != null ? list1 : list2;
        }
        if(list1 != null){
            temp.next = list1;
        }
        if(list2 != null){
            temp.next = list2;
        }
        return h;
    }

}