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

        if (head == null || k <= 1) {
            return head;
        }

        ListNode temp = head;
        ListNode previousLast = null;

        while (temp != null) {

            ListNode kthNode = getKthNode(temp, k);

            if (kthNode == null) {
                if (previousLast != null) {
                    previousLast.next = temp;
                }
                break;
            }

            ListNode nextNode = kthNode.next;
            kthNode.next = null;

            reverseList(temp);

            if (temp == head) {
                head = kthNode;
            } else {
                previousLast.next = kthNode;
            }

            previousLast = temp;
            temp = nextNode;
        }

        return head;
    }

    private ListNode getKthNode(ListNode current, int k) {

        while (current != null && k > 1) {
            current = current.next;
            k--;
        }

        return current;
    }

    private ListNode reverseList(ListNode head) {

        ListNode previous = null;
        ListNode current = head;

        while (current != null) {

            ListNode front = current.next;
            current.next = previous;
            previous = current;
            current = front;
        }

        return previous;
    }
}
