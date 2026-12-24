class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer>set= new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            set.put(nums[i],i);
        }
        for(int i = 0;i<nums.length;i++){
            int component = target - nums[i];
            if(set.containsKey(component) && set.get(component)!= i){
                return new int[]{i,set.get(component)};
            }
            
        }
        
      return new int[0]  ;

        
    }
}
