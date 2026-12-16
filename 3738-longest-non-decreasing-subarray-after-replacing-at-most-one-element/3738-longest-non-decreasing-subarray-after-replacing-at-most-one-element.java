class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        int[] suff = new int[n];
        pre[0] = 1;
        suff[n-1] = 1;
        for(int i = 1; i < n; i++) {
            if(nums[i] >= nums[i-1])
                pre[i] = pre[i-1] + 1;
            else
                pre[i] = 1;
        }
        for(int i = n-2; i >= 0; i--) {
            if(nums[i] <= nums[i+1])
                suff[i] = suff[i+1] + 1;
            else
                suff[i] = 1;
        }
        int max = 1;
        for(int i = 0; i < n; i++) {
            max = Math.max(max, pre[i]);
            max = Math.max(max, suff[i]);

            int p = (i == 0 ? 0 : pre[i-1]);
            int s = (i == n-1 ? 0 : suff[i+1]);
            // only merge with one side 
            max = Math.max(max, p + 1);
            max = Math.max(max, s + 1);
            // Merge both sides
            if(i > 0 && i < n-1 && nums[i-1] <= nums[i+1]) {
                max = Math.max(max, p + s + 1);
            }
        }

        return max;
    }
}