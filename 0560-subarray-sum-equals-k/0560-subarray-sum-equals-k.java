class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer,Integer> preSum = new HashMap<>();
        preSum.put(0,1);//There's one array with prefix sum = 0 i.e., []
        int curSum = 0, cnt = 0;
        for(int i = 0; i < n ; i ++){
            curSum += nums[i];
            int sumToRemove = curSum - k;
            cnt += preSum.getOrDefault(sumToRemove, 0);
            preSum.put(curSum, preSum.getOrDefault(curSum,0) + 1);
        }
        return cnt;
    }
}