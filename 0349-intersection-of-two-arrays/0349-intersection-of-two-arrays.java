class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
      Set<Integer> set1 = new HashSet<>();
      Set<Integer> set2 = new HashSet<>();

      for(int n:nums1){
        set1.add(n);
      }
      for(int i=0;i<nums2.length;i++){
        if(set1.contains(nums2[i])){
            set2.add(nums2[i]);
        }
      }

      return set2.stream().mapToInt(Integer::intValue).toArray();
    }
}