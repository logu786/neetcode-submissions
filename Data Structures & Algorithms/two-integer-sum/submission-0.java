class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> opmap = new HashMap<>();
        for (int i=0;i<nums.length;i++){
            int com=target-nums[i];
            if(opmap.containsKey(com)) {
                return new int[]{opmap.get(com), i};
            }
            opmap.put(nums[i], i);
        }
        return new int[0];
    }
}
