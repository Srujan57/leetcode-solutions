class Solution {
    public int search(int[] nums, int target) {
        int result = -1;
        int start = 0;
        int end = nums.length - 1;
        int mid = nums.length/2;

        while(start <= end && nums[mid] != target){
            mid = start + ((end - start)/2);
            if(target < nums[mid]){
                end = mid - 1;
            }else if(target > nums[mid]){
                start = mid + 1;
            }
        }     
        if(target == nums[mid]){
            result = mid;
        }
        return result;

    }
}
