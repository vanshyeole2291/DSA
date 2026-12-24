class Solution {
    public int findMaxLength(int[] nums) {
        int length = 0;
        int sum=0;

        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);

        for(int i=0;i<nums.length;i++){
            sum+= (nums[i]==0)?-1:1;

            if(map.containsKey(sum)){
                int l = i-map.get(sum);
                length = Math.max(length,l);
            }else{
                map.put(sum,i);
            }
        }
        return length;
    }
}