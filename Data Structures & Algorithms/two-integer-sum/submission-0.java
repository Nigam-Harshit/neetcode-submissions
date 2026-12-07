class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> yeHashMap = new HashMap<>();
        for (int i=0;i<nums.length;i++){
            int req = target-nums[i];
            if(yeHashMap.containsKey(req)){
                return new int[] {yeHashMap.get(req), i};
            }

            yeHashMap.put(nums[i], i);
        }

        return new int[] {};
    }
}
