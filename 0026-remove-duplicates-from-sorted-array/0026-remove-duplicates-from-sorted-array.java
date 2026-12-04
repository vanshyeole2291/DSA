class Solution {
    public int removeDuplicates(int[] nums) {
       int f = 1;
       for(int i=1;i<nums.length;i++){
        if(nums[i]!=nums[i-1]){
            nums[f]=nums[i];
            f++;
        }
       }
       return f;
    }
}