class KthLargest {
    final Queue<Integer> pq;
    final int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.pq = new PriorityQueue(k);
        for (final int num : nums) add(num);
    }
    
    public int add(int val) {
        if (pq.size() < k) {
            pq.add(val);
            return pq.peek();
        }

        if (val > pq.peek()) {
            pq.remove();
            pq.add(val);
        }

        return pq.peek();
    }
}
