class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        int newTasks[][] = new int[n][3];

        for(int i=0;i<n;i++) {
            newTasks[i][0] = tasks[i][0];  // eq time
            newTasks[i][1] = tasks[i][1];  // pc time
            newTasks[i][2] = i;         // idx

        } 
        Arrays.sort(newTasks, (a,b) -> Integer.compare(a[0],b[0]));

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> {
                if (a[1] != b[1]) return Integer.compare(a[1], b[1]);
                return Integer.compare(a[2], b[2]);
            }
        );

        int[] res = new int[n];

        int currTime = 0;
        int i = 0;
        int resIdx = 0;


        while(resIdx<n) {
            while(i<n &&newTasks[i][0] <= currTime) {
                pq.offer(newTasks[i]);
                i++;
            }

            if(pq.isEmpty()) {
                currTime = newTasks[i][0];
                continue;
            }

            int task[] = pq.poll();

            res[resIdx++] = task[2];
            currTime += task[1];
            
        }


        // while (resultIndex < n) {
        //     // Add all tasks that have arrived
        //     while (i < n && newTasks[i][0] <= currTime) {
        //         pq.offer(newTasks[i]);
        //         i++;
        //     }

        //     // CPU is idle → jump to next task's enqueue time
        //     if (pq.isEmpty()) {
        //         currTime = newTasks[i][0];
        //         continue;
        //     }

        //     // Pick shortest processing time
        //     int[] task = pq.poll();

        //     res[resultIndex++] = task[2];

        //     // Process task
        //     currTime += task[1];
        // }
        return res;
    }
}
