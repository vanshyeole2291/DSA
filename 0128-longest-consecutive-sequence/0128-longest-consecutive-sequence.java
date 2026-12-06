class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> s= new HashSet<>();

        for(int n: nums){
            s.add(n);
        }
        int m =0;
        
        for(int n:s){
            if(!s.contains(n-1)){
                int curr_num=n;
                int streak = 1;
                while(s.contains(curr_num+1)){
                    curr_num++;
                    streak++;
                }
                m=Math.max(m,streak);
            }
        }
        return m;
    }
}