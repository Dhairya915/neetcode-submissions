/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {

        if(intervals.size() == 0){
            return 0;
        }
        else if(intervals.size() == 1){
            return 1;
        }
        
        int n = intervals.size();
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        int[] start = new int[n];
        int[] end = new int[n];
        int maxCount = 1;
        int count = 1;

        for(int i=0 ; i<n ; i++){
            start[i] = intervals.get(i).start;
            end[i] = intervals.get(i).end;
        }

        minHeap.offer(end[0]);
        
        for(int i=1 ; i<n ; i++){
            
            //meeting finish before next one start
            while(!minHeap.isEmpty() && minHeap.peek() <= start[i]){
                minHeap.poll();
                count--;
            }

            minHeap.offer(end[i]);
            count++;
            maxCount = Math.max(maxCount,count);
        
        }

        return maxCount;
    }
}
