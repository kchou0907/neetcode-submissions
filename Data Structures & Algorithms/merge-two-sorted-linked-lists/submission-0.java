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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode oc = list1;
        ListNode tc = list2;

        ListNode merged = new ListNode(-1);
        ListNode mc = merged;
        
        while (oc != null && tc != null) {
            if (oc.val <= tc.val) {
                mc.next = oc;
                oc = oc.next;
            } else {
                mc.next = tc;
                tc = tc.next;
            }
            mc = mc.next;
        }

        if (oc == null && tc != null) {
            mc.next = tc;
        }

        if (tc == null && oc != null) {
            mc.next = oc;
        }

        return merged.next;
    }
}