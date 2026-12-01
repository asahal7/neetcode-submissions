class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 1) return 1;
        if (nums.length == 0) return 0;
        Set<Integer> store = new HashSet<>();
        int maxSequence = 1;

        for (int n : nums) {
            store.add(n);
        }

        for (int i = 0; i < nums.length; i++) {
            if (store.contains(nums[i] - 1)) continue;
            int length = 1;
            int a = 1;
            while (store.contains(nums[i] + a)) {
                length++;
                maxSequence = Math.max(maxSequence , length);
                a++;
            }
        }
        return maxSequence;
    }
}
