class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        if(nums.length<1) return null;
        Set<Integer> set = new HashSet<>();
        List<Integer>  list = new ArrayList<>();
        for(int n : nums){
            if(!set.add(n)){
                list.add(n);
            }
        }
        return list;
    }
}