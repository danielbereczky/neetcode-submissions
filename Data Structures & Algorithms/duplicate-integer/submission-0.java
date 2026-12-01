class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> vals = new HashSet<Integer>();

        int size = 0;
        for(int i = 0; i < nums.length; i++){
            vals.add(nums[i]);
        }
        return vals.size() != nums.length ? true:false;
    }
}