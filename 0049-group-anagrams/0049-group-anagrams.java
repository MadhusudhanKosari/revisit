class Solution {
    public boolean checkAnagrams(String wrd1,String wrd2){
        int freq[] = new int[26];
        if(wrd1.length() != wrd2.length()) return false;
        for(char ch : wrd1.toCharArray()){
            freq[ch-'a']++;
        }
        for(char ch : wrd2.toCharArray()){
            freq[ch-'a']--;
        }
        for(int num : freq){
            if(num != 0){
                return false;
            }
        }
        return true;
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        int n = strs.length;
        boolean check[] = new boolean[n];
        for(int i = 0;i<n;i++){
            List<String> ans = new ArrayList<>();
            if(!check[i]){
                ans.add(strs[i]);
                check[i] = true;
                for(int j = i+1;j<n;j++){
                    if(!check[j]){
                        if(checkAnagrams(strs[i],strs[j])){
                            ans.add(strs[j]);
                            check[j] = true;
                        }
                        
                    }
                }
                res.add(ans);
            }
        }
        return res;
    }
}