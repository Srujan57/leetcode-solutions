class Solution {
    public int findMaxLength(int[] nums) {
        int score = 0;
        Map<Integer, Integer> map = new HashMap<>();
        int longest = 0;
        map.put(0, -1);
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 1){
                score += 1;
            }else{
                score -= 1;
            }
            if(!map.containsKey(score)){
                map.put(score, i);
            }else{
                longest = Math.max(longest, i - map.get(score));
            }
        }

        return longest;
    }
}
