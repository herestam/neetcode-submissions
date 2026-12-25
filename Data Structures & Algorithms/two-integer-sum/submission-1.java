class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Option 1 
        // for (int i= 0; i < nums.length; i++){
        //     for (int j = i + 1; j < nums.length; j++){
        //         if (nums[i] + nums[j] == target){
        //             return new int[]{i,j};
        //         }
        //     }
        // }
        // return new int[]{};
        // option 2
        // save the value of arr as a key in the hashmap
        Map<Integer, Integer> arr = new HashMap<>();

        for (int i = 0; i < nums.length; i++){
            int com = target - nums[i];
            if (arr.containsKey(com)){
                return new int[]{arr.get(com), i};
            }
            arr.put(nums[i], i);
        }
        return new int[]{};
    }
}
