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
    public ListNode reverseEvenLengthGroups(ListNode head) {
        // Group 1 hamesha size 1 (odd) hota hai, toh head kabhi reverse nahi hoga
        ListNode prevGroupTail = head;
        int groupLen = 2;

        while (prevGroupTail.next != null) {
            // step1: count actual nodes in cuurent group
            ListNode curr = prevGroupTail;
            int count = 0;
            for (int i=0; i<groupLen && curr.next != null; i++) {
                curr = curr.next;
                count++;
            }

            // step2: agr count odd hai toh kuch bhi reverse mt kro
            if (count % 2 != 0) {
                prevGroupTail = curr; // curr is the tail of this odd group
            }
            // step3: agr count even hai toh is group ko in-place reverse kro
            else {
                ListNode groupHead = prevGroupTail.next; 
                ListNode nextGroupHead = curr.next;

                // standard Linked List reversal for 'count' nodes
                ListNode prev = nextGroupHead;
                ListNode node = groupHead;
                for (int i=0; i<count; i++) {
                    ListNode nextNode = node.next;
                    node.next = prev;
                    prev = node;
                    node = nextNode;
                }
                // re-attach reversed group with previous part
                prevGroupTail.next = prev;
                prevGroupTail = groupHead;
            }
            groupLen++;
        }
        
        return head;
    }   
}