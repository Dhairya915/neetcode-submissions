class Solution {
    public int findKthLargest(int[] nums, int k) {
       PriorityQueue<Integer> hm = new PriorityQueue<>();

       for(int i=0 ; i<k ; i++){
            hm.offer(nums[i]);
       }

       for(int i=k ; i<nums.length; i++){
            int top = hm.poll();
            int max = Math.max(top,nums[i]);
            hm.offer(max);
       } 

       return hm.poll();
    }
}
