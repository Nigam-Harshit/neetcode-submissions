class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set <Integer> intKaSet= new HashSet<> () ;
            for (int i =0;i<nums.length;i++){
                if(intKaSet.contains(nums[i])){
                    return true;
                }
                intKaSet.add(nums[i]);
            }
            return false;

    }
}