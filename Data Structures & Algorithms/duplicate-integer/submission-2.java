class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> opmap = new HashMap<>();
        for (int i=0; i<nums.length; i++){
            if (opmap.containsKey(nums[i])) {
                return true;
            }
            opmap.put(nums[i], i);
        }
        return false;
    }
}