class Solution {
    public int findKthLargest(final int[] nums, final int k) {
        final Queue<Integer> pq = new PriorityQueue(Comparator.comparingInt(Integer::intValue).reversed());
        for (final int num : nums) pq.add(num);

        for (int i = 0; i < k-1; ++i) pq.remove();
        return pq.remove();
    }
}
