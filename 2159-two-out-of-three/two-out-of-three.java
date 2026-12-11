class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
          HashMap<Integer,Integer> h2 = new HashMap<>();
              HashMap<Integer,Integer> h3 = new HashMap<>();
                 Set<Integer> l = new HashSet<>();
                  for(int i = 0;i<nums2.length;i++){
                    h2.put(nums2[i],nums2[i]);
                  }
                   
                  for(int i = 0;i<nums3.length;i++){
                    h3.put(nums3[i],nums3[i]);
                  }
                 
                  for(int i = 0;i<nums1.length;i++){
                   if(h2.get(nums1[i])  != null && nums1[i] == h2.get(nums1[i]) ){
                    l.add(nums1[i]);
                    continue;
                   }
                   if(h3.get(nums1[i])  != null && nums1[i] == h3.get(nums1[i])){
                    l.add(nums1[i]);
                    continue;
                   }
                   

                  }
                  for(int i = 0;i<nums2.length;i++){
                     if (h3.containsKey(nums2[i])) {
                        l.add(nums2[i]);
    }
                  }
                  return new ArrayList<>(l);
    }
}