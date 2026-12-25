class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++){
            int target = -nums[i];
            int start = i +1;
            int end = nums.length - 1;
            if(i != 0 && nums[i] == nums[i-1]){
                continue;
            }
            while(start < end){
                int sum = nums[start] + nums[end];
                if(sum < target){
                    start ++;
                }else if (sum > target){
                    end --;
                }else{
                    List<Integer> triplet = new ArrayList<>();
                    triplet.add(nums[start]);
                    triplet.add(nums[end]);
                    triplet.add(nums[i]);
                    result.add(triplet);
                    start ++;
                    end --;
                    while(nums[start] == nums[start - 1] && start < end){
                        start ++;
                    }
                }
            }
        }
        return result;
    }
}
