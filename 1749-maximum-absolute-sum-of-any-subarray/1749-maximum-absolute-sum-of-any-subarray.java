class Solution {
    public int maxAbsoluteSum(int[] nums) {

        int minSum=0;
        int maxSum=0;
        int answer=0;

        for(int i=0;i<nums.length;i++){
            

            maxSum=Math.max(nums[i],maxSum+nums[i]);

            minSum=Math.min(nums[i],minSum+nums[i]);

            answer=Math.max(answer,Math.max(Math.abs(maxSum),Math.abs(minSum)));


        }

        return answer;
        
    }
}