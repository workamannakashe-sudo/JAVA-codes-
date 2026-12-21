class Solution {
    public boolean check(int[] nums) {
    
      int n=nums.length;
        int drops=0;
        for(int i=0;i<n;i++){
            int next = nums[(i+1)%n];
            if(nums[i]>next){
                drops++;
            }
        }
        return drops<= 1;

    }
}