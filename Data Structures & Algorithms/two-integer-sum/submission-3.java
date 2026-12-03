class Solution {
    public int[] twoSum(int[] nums, int target) {
         Map<Integer, Integer> seen = new HashMap<>();
        for(int i = 0; i<nums.length; i++){
            
           int answer = target - nums[i];
           if(seen.get(answer) != null){
            
            if(i<seen.get(answer)){
            return  new int[]{i,seen.get(answer)};
           }else{
            return  new int[]{seen.get(answer),i};
           }
           }
           
           else seen.put(nums[i], i);
        }
         throw new IllegalArgumentException("no pair: "+ target);
    }
}
