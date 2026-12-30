class KthLargest {

    int k;
    PriorityQueue<Integer> pq;

    public KthLargest(int k, int[] nums) {
        this.pq = new PriorityQueue<>();
        this.k = k;
        for(Integer num : nums){
            add(num);
        }
    }
    
    public int add(int val) {

        pq.offer(val);
        if(pq.size() > k) pq.poll();
        return pq.peek();
        
    }
}
