package LINKEDLIST;

public class middle {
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
//    class Solution {
//        public ListNode middleNode(ListNode head) {
//            ListNode dummy = new ListNode(-1);
//            dummy.next=head;
//            ListNode slow=dummy;
//            ListNode fast=dummy;
//
//            // HERE NEXT.NEXT KE LIYE PEHELE VO NEXT CHECK KREGA WAHAN NULL HUA TO NEXT POINTER NHI MILEGA TO EXCEPTION THROW KREGA ISILIYE WE NEED TO CHECK BOTH CONDITION
//
//
//            while (fast.next != null && fast.next.next != null){
//
//                fast=fast.next.next;
//                slow=slow.next;
//            }
//
//            return slow.next;
//        }
//    }
}
