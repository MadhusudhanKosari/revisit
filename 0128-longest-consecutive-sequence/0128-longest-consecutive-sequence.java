class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if(n<=0) return 0;
        HashSet<Integer> hs = new HashSet<>();
        for(int num : nums){
            hs.add(num);
        }
        int maxi = Integer.MIN_VALUE;
        for(int num : hs){
            if(!hs.contains(num-1)){
                int curr = num;
                int len = 1;
                while(hs.contains(curr+1)){
                    curr++;
                    len++;
                }
                maxi = Math.max(maxi,len);
            }
        }
        return maxi;
    }
}