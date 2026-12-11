class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int N = nums.length;

        //MAX pq of tuples (value,index), ordered based on their values
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->b[0] - a[0]);
        for(int i = 0; i < k; i++){
            pq.add(new int[]{nums[i],i});
        }
        int[] res = new int[N-k+1];
        res[0] = pq.peek()[0];

        int l = 1, r = k;
        while(r < N){
            pq.offer(new int[]{nums[r],r});
            while(pq.peek()[1] < l){
                pq.poll();
            }
            res[l] = pq.peek()[0];
            l++;
            r++;
        }
        return res;
        
    }
}
