class Solution {
    public int maxSubArray(int[] nums) {
        int current_Sum = nums[0];
        int overAll_Sum = nums[0];

        for(int i = 1; i < nums.length; i++){
            if(current_Sum >= 0){
                current_Sum += nums[i];
            }
            else{
                current_Sum = nums[i];
            }

            if(current_Sum > overAll_Sum){
                overAll_Sum = current_Sum;
            }
        }

        return overAll_Sum;
    }
}