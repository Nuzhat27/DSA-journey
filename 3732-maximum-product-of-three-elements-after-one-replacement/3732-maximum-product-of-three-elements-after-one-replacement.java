class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long ans = 1_00_000;
        long a = Math.abs((long) nums[0] * nums[1]);
        long b = Math.abs((long) nums[n-1] * nums[n-2]);
        long c = Math.abs((long) nums[0] * nums[n-1]);
        ans *= Math.max(a,Math.max(b,c));

        return ans;
    }
}