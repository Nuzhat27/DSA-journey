class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int total = 0, lt = 0 , rt = n-1;
        while(lt < rt){
            int ht = Math.min(height[lt], height[rt]);
            total = Math.max(ht* (rt - lt), total);
            if(height[lt] <= height[rt]){
                lt ++;
            }
            else rt --;
        }
        return total;
    }
}