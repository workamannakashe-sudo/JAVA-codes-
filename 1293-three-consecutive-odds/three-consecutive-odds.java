class Solution {
    public boolean threeConsecutiveOdds(int[] arr) {
         int oddc = 0;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] % 2 != 0) {
                oddc++;

                if(oddc == 3) {
                    return true;
                }
            }
            else {
                oddc = 0;
            }
        }

        return false;
    }
}