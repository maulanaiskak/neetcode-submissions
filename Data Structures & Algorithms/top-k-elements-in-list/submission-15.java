class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        var freq = new HashMap<Integer, Integer>();

        for (var num : nums) {
            freq.merge(num, 1, Integer::sum);
        }

        var minHeap = new PriorityQueue<Integer>(Comparator.comparingInt(freq::get));

        for (var num : freq.keySet()) {
            minHeap.offer(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        var result = new int[k];

        for (var i = 0; i < k; i++) {
            result[i] = minHeap.poll();
        }

        return result;
    }
}
