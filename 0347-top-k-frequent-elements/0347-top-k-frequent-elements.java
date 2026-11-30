class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        int ans[] = new int[k];
        HashMap<Integer,Integer> hm = new HashMap<>();
        int idx = 0;
        for(int i = 0;i<n;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }
        List<Map.Entry<Integer,Integer>> sortedArray = new ArrayList<>(hm.entrySet());
        sortedArray.sort((a,b) -> Integer.compare(b.getValue(),a.getValue()));
        Map<Integer, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<Integer, Integer> entry : sortedArray) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        for(Map.Entry<Integer,Integer> entry : sortedMap.entrySet()){
            if(idx < k){
                ans[idx++] = entry.getKey();
            }
        }
        return ans;
    }
}