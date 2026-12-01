class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 1) return 1;
        if (nums.length == 0) return 0;
        Set<Integer> store = new HashSet<>();
        int maxSequence = 1;

        for (int n : nums) {
            store.add(n);
        }

        for (int n : store) {
            if (store.contains(n - 1)) continue;
            int length = 1;
            while (store.contains(n + length)) {
                length++;
            }
            maxSequence = Math.max(maxSequence , length);
        }
        return maxSequence;
    }
}
