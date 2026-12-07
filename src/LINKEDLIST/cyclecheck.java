package LINKEDLIST;

public class cyclecheck {

    /* LeetCode


     * Definition for singly-linked list.
     * class ListNode {
     *     int val;
     *     ListNode next;
     *     ListNode(int x) {
     *         val = x;
     *         next = null;
     *     }
     * }
     */
//    public class Solution {
//        public ListNode detectCycle(ListNode head) {
//            ListNode fast=head;
//            ListNode slow=head;
//            // nulljana hai to ye wali condition lagegi
//            while (fast!=null && fast.next!=null){
//                fast= fast.next.next;
//                slow=slow.next;
//
//                if (slow==fast){
//                    //cycle exist
//
//                    ListNode entry =head;
//                    while (entry!=slow){
//                        entry=entry.next;
//                        slow=slow.next;
//                    }
//                    return entry;
//                }
//            }
//            return null;
//
//        }
//    }
}
