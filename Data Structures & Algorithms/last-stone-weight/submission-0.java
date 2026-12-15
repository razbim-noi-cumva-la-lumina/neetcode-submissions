class Solution {
    public int lastStoneWeight(final int[] stones) {
        final Queue<Integer> pq = new PriorityQueue<Integer>(
            Comparator.comparingInt(Integer::intValue).reversed()
        );
        for (final int num : stones) pq.add(num);

        while (pq.size() > 1) {
            final int x = pq.remove();
            final int y = pq.remove();
            if (x == y) continue;
            pq.add(Math.abs(x - y));
        }

        return pq.isEmpty() ? 0 : pq.remove();
    }
}
