class Solution {
    public int[] topKFrequent(int[] nums, int k) { 

        int[] mostfreq = new int[k];

        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        } 

        PriorityQueue<Integer> minheap = new PriorityQueue<>(
            Comparator.comparingInt(freqMap::get)
        );
        minheap.addAll(freqMap.keySet());
        int removals = minheap.size();
        for (int i = 0; i < removals - k; i++) {
            minheap.poll();
        }

        for (int j = 0; j < k; j++) {
            mostfreq[j] = minheap.poll();
        }

        return mostfreq;
    }
}
