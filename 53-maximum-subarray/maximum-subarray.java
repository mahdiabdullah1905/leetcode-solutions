class Solution {
    public int maxSubArray(int[] nums) {
        int bestending = 0;
        int ans = nums[0];
        for(int i = 0; i<nums.length;i++){
            int v1 = bestending + nums[i];
            int v2 = nums[i];

            bestending = Math.max(v1,v2);
            ans = Math.max(bestending,ans);
        }
        return ans;
    }
}