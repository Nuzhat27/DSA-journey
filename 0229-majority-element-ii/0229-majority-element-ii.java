class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
      int cnt1 = 0,cnt2 = 0, el1 = -1, el2 = -1;
      for(int num : nums){
        if(num == el1)cnt1 ++;
        else if(num == el2)cnt2 ++;
        else if(cnt1 == 0 ){
          cnt1 = 1;
          el1 = num;
        }
        else if(cnt2 == 0){
          cnt2 = 1;
          el2 = num;
        }
        else {
          cnt1--; cnt2 --;
        }
      }
      cnt1 = 0; cnt2 = 0;
      for(int num : nums){
        if(num == el1)cnt1++;
        if(num == el2)cnt2 ++;
      }
      int target = n / 3 + 1;
      List<Integer> res = new ArrayList<>();
      if(cnt1 >= target)res.add(el1);
      if(cnt2 >= target && el2 != el1)res.add(el2);
      return res;
    }
}