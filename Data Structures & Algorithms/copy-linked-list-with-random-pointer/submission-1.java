/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head == null) return null;

        Node newHead = new Node(head.val);
        Node cur = head;
        Node copy = newHead;
        HashMap<Node,Node> map = new HashMap<>();

        while(cur != null){
            map.put(cur,copy);

            if(cur.next != null){
                Node next = new Node(cur.next.val);
                copy.next = next;
                copy = next;
            }
            cur = cur.next;

        }
        copy = newHead;
        cur = head;
        while(copy != null){
            if(cur.random != null){
                copy.random = map.get(cur.random);
            }
            copy = copy.next;
            cur = cur.next;
        }
        return newHead;

        
    }
}
