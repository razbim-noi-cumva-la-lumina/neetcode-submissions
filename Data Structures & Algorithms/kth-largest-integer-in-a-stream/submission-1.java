class KthLargest {
    final Queue<Integer> pq;
    final int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.pq = new PriorityQueue(k);
        for (final int num : nums) add(num);
    }
    
    public int add(final int val) {
        pq.add(val);
        if (pq.size() > k) pq.remove();
        return pq.peek();
    }
}
