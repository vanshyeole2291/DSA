class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] temp = new int[nums.length];
        int posindex=0,negindex=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                temp[posindex]=nums[i];
                posindex+=2;
            }else{
                temp[negindex] = nums[i];
                negindex+=2;
            }
        }
        return temp;
    }
}