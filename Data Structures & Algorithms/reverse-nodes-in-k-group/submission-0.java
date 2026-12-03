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
        ListNode left = head;
        ListNode right = left;
        ListNode prev = null;
        ListNode lastListPrev = null;
        ListNode headOfList = null;
        ListNode newHead = null;
        int count = 0;

        while(right != null){

            while(right != null && count != k){
                prev = right;
                right = right.next;
                count++;
            }
            
            if(count == k){
                newHead = reverse(left , count);
            }else{
                if(lastListPrev != null){
                    lastListPrev.next = left;
                    break;
                }
                else{
                    break;
                }
            }

            if(lastListPrev != null){
                lastListPrev.next = newHead;
            }else{
                headOfList = newHead;
            }

            lastListPrev = left;
            left.next = right;
            left = right;
            count = 0;
        }

        return headOfList != null ?  headOfList :  head;
    }

    public ListNode reverse(ListNode head , int step){
        ListNode curr = head;
        ListNode prev = null;
        ListNode next = null;

        while(step > 0){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            step--;
        }

        return prev;
    }
}
