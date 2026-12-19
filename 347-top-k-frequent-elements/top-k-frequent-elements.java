class Solution {
    public int[] topKFrequent(int[] nums, int k) {
                  int[] freq = new int[nums.length];
        int[] ans = new int[k];

        for(int i = 0; i < nums.length; i++) {
            for(int j = 0; j < nums.length; j++) {
                if(nums[i] == nums[j]) {
                    freq[i]++;
                }
            }
        }

        for(int i = 0; i < k; i++) {
            int max = 0;
            int index = 0;

            for(int j = 0; j < nums.length; j++) {
                if(freq[j] > max) {
                    max = freq[j];
                    index = j;
                }
            }

            ans[i] = nums[index];

            for(int j = 0; j < nums.length; j++) {
                if(nums[j] == nums[index]) {
                    freq[j] = 0;
                }
            }
        }

        return ans;
    }
}