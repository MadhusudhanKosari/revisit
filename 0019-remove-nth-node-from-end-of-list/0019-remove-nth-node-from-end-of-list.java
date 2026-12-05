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
    public ListNode reverseLinkedList(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        while(curr != null){
            ListNode newNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = newNode;
        }
        return prev;
    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        head = reverseLinkedList(head);
        if(n==1){
            head = head.next;
        }
        else{
            ListNode curr = head;
            for(int i = 1;i<n-1;i++){
                curr = curr.next;
            }
            curr.next = curr.next.next;
        }
        head = reverseLinkedList(head);
        return head;
    }

}