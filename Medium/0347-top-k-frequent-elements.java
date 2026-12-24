class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] result = new int[k];
        Map<Integer, Integer> counter = new HashMap<>();
        for(int i = 0; i < nums.length; i ++){
            if(!counter.containsKey(nums[i])){
                counter.put(nums[i], 1);
            }else{
                counter.put(nums[i], counter.get(nums[i]) + 1);
            }
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(
            (a,b) -> Integer.compare(counter.get(b),counter.get(a))
        );
        maxHeap.addAll(counter.keySet());

        for(int i = 0; i < k; i ++){
            result[i] = maxHeap.poll();
        }
        return result;
    }
}
