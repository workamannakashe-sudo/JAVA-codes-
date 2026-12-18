class Solution {
    public boolean validMountainArray(int[] arr) {
        int n= arr.length;
        int left=0;

        while(left+1<n && arr[left+1]>arr[left]){
            left++;
        }

        int right=n-1;

        while(right>0 && arr[right-1]>arr[right]){
            right--;
        }

        return left>0 && right<n-1 && left==right;
    }
}