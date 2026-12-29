class Solution {
    public int searchInsert(int[] nums, int target) {
        
        int low=0;
        int end=nums.length-1;

        while(low<=end){
            int mid= low + (end-low)/2;

            if(nums[mid]==target){
                return mid;
            }

           else if(nums[mid]<target){
                low=mid+1;
            }
            else{
                end=mid-1;
            }

            
        }
        return low;
    }
}