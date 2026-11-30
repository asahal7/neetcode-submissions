class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] output = new int[n];

        int left = 1;
        for (int i = 0; i < n; i++) {
            output[i] = left;        // product of everything before i
            left = left * nums[i];   // include nums[i] for the next position
        }

        int right = 1;
        for (int i = n - 1; i >= 0; i--) {
            output[i] = output[i] * right;   // multiply in everything after i
            right = right * nums[i];         // include nums[i] for the next position
        }

        return output;
    }
}