class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set =  new HashSet<>();

        while(n!=1 && !set.contains(n)){
            set.add(n);
            n=getnum(n);
        }
        return n==1;
    }
    int getnum(int n){
        int total = 0;
        while(n>0){
            int digit = n%10;
            total+=digit*digit;
            n/=10;
        }
        return total;
    }
}