class Solution {
    public boolean isPalindrome(int x) {
        long rev=0;
        int n=x;
        if(x<0){
            return false;
        }
        while(n!=0){
            int d = n%10;
            rev = rev*10+d;
            n/=10;
          
        }
        return rev==x;
    }
}