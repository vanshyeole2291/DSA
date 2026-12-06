class Solution {
    public int subarraySum(int[] nums, int k) {
        int m =0;
        int sum=0;
        for(int i:nums){
            sum+=i;
            if(sum<k){
                m++;
            }else if(sum>k){
                sum-=i;
            }else if(sum==k){
                m++;
            }
        }
        return m;
    }
}