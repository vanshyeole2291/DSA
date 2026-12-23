class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int n:nums){
            set.add(n);
        }
        int ans=0;
        for(int n: set){
            if(!set.contains(n-1)){
                int curr=n;
                int streak=1;
                while(set.contains(curr+1)){
                    curr++;
                    streak++;
                }
                ans=Math.max(ans,streak);
            }  
        }
        return ans;
    }
}