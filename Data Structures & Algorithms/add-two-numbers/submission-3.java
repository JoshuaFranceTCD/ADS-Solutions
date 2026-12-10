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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        return add(l1,l2,0);

    }
    public ListNode add(ListNode l1, ListNode l2, int carry){

        if(l1 == null && l2 == null && carry == 0){
            return null;
        }

        int v1 = l1 != null? l1.val : 0;
        int v2 = l2 != null? l2.val : 0;
        

        int sum = v1 + v2 + carry;
        int newCarry = 0;
        if(sum >= 10){
            newCarry = 1;
            sum -= 10;
        }
        return new ListNode(sum,add(l1 != null? l1.next : l1,
            l2 != null ? l2.next : l2, newCarry));        
    }

}
