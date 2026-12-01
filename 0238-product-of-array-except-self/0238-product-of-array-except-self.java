class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int ans[] = new int[n];
        int pro = 1;
        int withOut = 1;
        int zeroCount = 0;
        for(int num : nums){
            if(num == 0) zeroCount++;
            if(num != 0) withOut *= num;
            pro *= num;
        }
        if(zeroCount>=2) return ans;
        for(int i = 0;i<n;i++){
            if(nums[i] != 0 ){
                ans[i] = pro/nums[i];
            }
            else{
               ans[i] = withOut;
            }
        }
        return ans;
    }
}