class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k <= 1)return 0;
        int n = nums.length;
        int curProduct = 1, cnt = 0, left = 0;
        for(int right = 0; right < n ; right ++){
            curProduct *= nums[right];
            while(curProduct >= k){
                curProduct /= nums[left];
                left += 1;
            }
            cnt += (right - left + 1);
        }
        return  cnt;
    }
}