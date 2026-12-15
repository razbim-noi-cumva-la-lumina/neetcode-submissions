class Solution {
    public int[][] kClosest(int[][] points, int k) {
        final Queue<int[]> pq = new PriorityQueue<int[]>(
            Comparator.<int[]>comparingDouble(p -> p[0] * p[0] + p[1] * p[1])
        );

        for (final int[] num : points) pq.add(num);

        final int[][] res = new int[k][];
        for (int i = 0; i < k; ++i) res[i] = pq.remove();
        return res;
    }
}
