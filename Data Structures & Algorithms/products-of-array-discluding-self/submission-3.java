class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] output = new int[nums.length];
        int zero = 0;
        int productNoZero = 1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                zero++;
                continue;
            }
            productNoZero = productNoZero * nums[i];
        } 
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] == 0 && zero == 1) {
                output[j] = productNoZero;
            }

            else if (zero >= 1) {
                output[j] = 0;
            }
            else {
                output[j] = productNoZero / nums[j];
            }
        }
        return output;
    }
}  
