class Solution {
    public List<Integer> findDuplicates(int[] nums) {
         List<Integer> array = new ArrayList<>();
        int[] count = new int[nums.length + 1];

        for(int i = 0; i < nums.length; i++) {

            count[nums[i]]++;

            if(count[nums[i]] == 2) {
                array.add(nums[i]);
            }
        }

        return array;
            }
        }