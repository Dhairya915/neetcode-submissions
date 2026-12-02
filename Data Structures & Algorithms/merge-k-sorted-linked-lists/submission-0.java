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
    class Pair{
        ListNode value;
        int listNumber;

        Pair(ListNode value , int listNumber){
            this.value = value;
            this.listNumber = listNumber;
        }
    }

    public ListNode mergeKLists(ListNode[] lists) {
        
        PriorityQueue<Pair> minHeap = new PriorityQueue<>(
            (a , b) -> a.value.val - b.value.val
        );

        for(int i=0 ; i<lists.length ; i++){
            if(lists[i] != null){
                minHeap.offer(new Pair(lists[i] , i));
            }
        }

        ListNode answer = new ListNode(0);
        ListNode current = answer;

        while(!minHeap.isEmpty()){
            Pair top = minHeap.poll();

            current.next = top.value;
            current = current.next;

            if(top.value.next != null){
                minHeap.offer(new Pair(top.value.next , top.listNumber));
            }
        }

        return answer.next;
    }
}
