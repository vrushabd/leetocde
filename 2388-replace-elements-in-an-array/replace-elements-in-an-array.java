class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
          HashMap<Integer,Integer> h = new HashMap<>();
          for(int i=0;i<nums.length;i++){
            h.put(nums[i],i);
          } 
          int i = 0;
          while(i<operations.length){
           int n =  h.get(operations[i][0]);
           nums[n] = operations[i][1];
           h.remove(nums[n]);
           h.put(nums[n],n);
           i++;
          }
          return nums;
        }
       
    }
