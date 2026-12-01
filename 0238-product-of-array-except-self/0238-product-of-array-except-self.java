class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int ans[] = new int[n];
        // int pro = 1;
        // int withOut = 1;
        // int zeroCount = 0;
        // for(int num : nums){
        //     if(num == 0) zeroCount++;
        //     if(num != 0) withOut *= num;
        //     pro *= num;
        // }
        // if(zeroCount>=2) return ans;
        // for(int i = 0;i<n;i++){
        //     if(nums[i] != 0 ){
        //         ans[i] = pro/nums[i];
        //     }
        //     else{
        //        ans[i] = withOut;
        //     }
        // }
        // return ans;
        int prefixPro[] = new int[n];
        int sufixPro[] = new int[n];
        prefixPro[0] = nums[0];
        for(int i = 1;i<n;i++){
            prefixPro[i] = prefixPro[i-1]*nums[i];
        }
        sufixPro[n-1] = nums[n-1];
        for(int i = n-2;i>=0;i--){
            sufixPro[i] = sufixPro[i+1]*nums[i];
        }
        ans[0] = sufixPro[1];
        ans[n-1] = prefixPro[n-2];
        for(int i = 1;i<n-1;i++){
            ans[i] = prefixPro[i-1]*sufixPro[i+1];
        }
        return ans;
    }
}