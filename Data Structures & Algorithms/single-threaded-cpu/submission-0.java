class Solution {
    
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;

        PriorityQueue<int[]> enqueueHeap = new PriorityQueue<>(
            (a, b) -> {
                if (a[0] != b[0]) {
                    return Integer.compare(a[0], b[0]);
                }
                return Integer.compare(a[1], b[1]);
            }
        );

        PriorityQueue<int[]> processingHeap = new PriorityQueue<>(
            (a, b) -> {
                if (a[0] != b[0]) {
                    return Integer.compare(a[0], b[0]);
                }
                return Integer.compare(a[1], b[1]);
            }
        );

        for (int i = 0; i < n; i++) {
            enqueueHeap.offer(new int[]{tasks[i][0], i});
        }

        int currentTime = 0;
        int[] result = new int[n];
        int count = 0;

        while (count < n) {

            if (processingHeap.isEmpty()) {
                currentTime = Math.max(currentTime, enqueueHeap.peek()[0]);
            }

            while (!enqueueHeap.isEmpty() &&
                enqueueHeap.peek()[0] <= currentTime) {

                int[] task = enqueueHeap.poll();
                int index = task[1];

                processingHeap.offer(
                    new int[]{tasks[index][1], index}
                );
            }

            int[] task = processingHeap.poll();

            result[count] = task[1];
            currentTime += task[0];
            count++;
        }

        return result;
    }

}