class Solution {
    class Pair {
        double distance;
        int[] arr;

        Pair(double distance, int[] arr) {
            this.distance = distance;
            this.arr = arr;
        }
    }

    public int[][] kClosest(int[][] points, int k) {

        int[][] result = new int[k][2];

        PriorityQueue<Pair> maxHeap = new PriorityQueue<>(
            (a , b) -> Double.compare(b.distance , a.distance)
        );

        for (int i = 0; i < k; i++) {
            double distance = Math.sqrt(Math.pow(points[i][0], 2) + Math.pow(points[i][1], 2));
            maxHeap.offer(new Pair(distance, points[i]));
        }

        for(int i=k ; i<points.length ; i++){
            Pair top = maxHeap.peek();
            double prevDist = top.distance;

            double newDist = Math.sqrt(Math.pow(points[i][0], 2) + Math.pow(points[i][1], 2));

            if(newDist < prevDist){
                maxHeap.poll();
                maxHeap.offer(new Pair(newDist, points[i]));
            }else{
                continue;
            }
        }

        int count = 0;
        while(!maxHeap.isEmpty()){
            Pair top = maxHeap.poll();

            result[count] = top.arr;
            count++;
        }

        return result;
    }
}
