class Solution {
    public int findLengthOfLCIS(int[] nums) {
         if(nums.length == 0) {
            return 0;
        }

        int max = 1;
        int min = 1;

        for(int i = 0; i < nums.length - 1; i++) {
            if(nums[i] < nums[i+1]) {
                max++;
            }
            else {
                max = 1;
            }

            min = Math.max(min, max);
        }

        return min;
    }
}