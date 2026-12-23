class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();

        int ans=0;
        int left=0;
        for(char ch: s.toCharArray()){
            while(!set.add(ch)){
               set.remove(s.charAt(left));
               left++;
            }
            ans=Math.max(ans,set.size());
        }
        return ans;
    }
}