class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character,Integer> map = new HashMap<>();

        for(char c : s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int length=0;
        boolean status =false;

        for(int n: map.values()){
            if(n%2==0){
                length+=n;
            }else{
                length+=n-1;
                status=true;
            }
        }
        return status? length+1:length;
    }
}