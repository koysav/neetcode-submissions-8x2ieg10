class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set <Integer> setNums = new HashSet<>();
            for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (setNums.contains(num)){
                return true;
            }
            else{
                setNums.add(num);
            }
        }
        return false;
    }
}
