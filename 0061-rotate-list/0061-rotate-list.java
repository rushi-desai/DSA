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
    public ListNode rotateRight(ListNode head, int k) {


       
        if(head == null || head.next == null) {
            return head;
        }

        int len =1;
        ListNode tail =head;

        while(tail.next != null){
            len++;
            tail = tail.next;

        }
         k = k % len;

        if(k == 0){
            return head;
        }

       

        tail.next = head;

       ListNode newLastNode = FindNthNode(head , len-k);
        ListNode newHead = newLastNode.next;
        newLastNode.next = null;


        return newHead;
        
    }


    ListNode FindNthNode(ListNode temp , int k ){
        int cnt=1;
        while(temp != null){
            if(cnt ==k){
                return temp;
            }
            cnt++;
            temp = temp.next;
        }
        return temp;
    }
}