class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        Set<Character> set = new HashSet<>();

        for(char c: allowed.toCharArray()){
            set.add(c);
        }
        int ans=0;

        for(String word: words){
            boolean s = true;
            for(char c : word.toCharArray()){
                if(!set.contains(c)){
                    s=false;
                }
            }
            if(s==true){
                ans++;
            }
        }
        return ans;
    }
}