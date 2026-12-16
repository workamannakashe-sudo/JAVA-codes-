class Solution {
    public int arraySign(int[] nums) {
        
           int multi = 1;

        for(int i = 0; i < nums.length; i++) {
            
            if(nums[i] == 0) {
                return 0;
            }

            if(nums[i] < 0) {
                multi = multi * -1;
            }
        }

        if(multi > 0) {
            return 1;
        }
        else if(multi < 0) {
            return -1;
        }
        else {
            return 0;
        }
    }
}