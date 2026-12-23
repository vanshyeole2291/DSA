class Solution {
    public int findPairs(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        Set<Integer> ans = new HashSet<>();

        for(int n:nums){
            if(set.contains(n-k)){
                ans.add(n-k);
            }
            if(set.contains(n+k)){
                ans.add(n);
            }
            set.add(n);
        }
        return ans.size();
    }
}