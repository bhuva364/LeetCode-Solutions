class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int len = Integer.MAX_VALUE;
        int sum = 0;
        int i = 0;

        for (int j = 0; j < n; j++) {
            sum += nums[j];

            while (sum >= target) {
                len = Math.min(len, j - i + 1);
                sum -= nums[i];
                i++;
            }
        }
        if(len==Integer.MAX_VALUE){
            return 0;
        }
        return len;
    }
}