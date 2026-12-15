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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head == null) return null;
        //System.out.println("Head = " +head.val );


  
        int count = 0;
        ListNode tail = head;

        while(count < k && tail != null){
            tail = tail.next;
            count++;
        }
        if(count < k){
            return head;
        }
        //System.out.println("Tail: " + (tail == null ? "null" : tail.val));
        ListNode prev = tail;
        ListNode cur = head;

        for(int i = 0; i < count; i++){
            //System.out.println("Cur: " + (cur == null ? "null" : cur.val) + " Prev: " + (prev == null? "null" : prev.val));
            ListNode temp = cur.next;
            cur.next = prev;
            prev = cur;
            cur = temp;
        }
        head.next = reverseKGroup(cur,k);
        return prev;



            


        
        
    }
}
