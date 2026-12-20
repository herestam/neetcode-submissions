class Solution {
    public static boolean hasDuplicate(int[] nums) {
        java.util.Arrays.sort(nums);

        int index = 0;
        for(int i = 0; i < nums.length; i++){
            for(int j = i + 1; j < nums.length; j++){
                if (nums[i] == nums[j]){
                    return true;
                }

            }
        }

        return false;
    }
}