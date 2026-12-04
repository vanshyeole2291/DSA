class Solution {
    public int dominantIndex(int[] nums) {
        int f  =-1;
        int s =-1;
        int idx =-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>f){
                s  = f;
                f = nums[i];
                idx =i;
            }else if(nums[i]>s){
                s=nums[i];
            }
        }
        
        return f>=2*s?idx:-1;
    }
}