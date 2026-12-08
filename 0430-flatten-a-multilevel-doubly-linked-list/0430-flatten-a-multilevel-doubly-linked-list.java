class Solution {
    public Node flatten(Node head) {
        Stack <Node> st = new Stack<>();
        Node temp = head;
        while(temp != null){
            if(temp.child != null){
                if(temp.next != null){
                    st.push(temp.next);
                }
                temp.next = temp.child;
                temp.child.prev = temp;
                temp.child = null;
            }
            if(temp.next == null &&!st.isEmpty() ){
                Node curr = st.pop();
                temp.next = curr;
                curr.prev = temp;
            }
            temp = temp.next;
        }
    return head;
    }
}