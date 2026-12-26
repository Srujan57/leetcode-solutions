class Solution {
    public int characterReplacement(String s, int k) {
        int longest = 0;
        int left = 0;
        Map<Character, Integer> counter = new HashMap<>();
        for(int right = 0; right < s.length(); right++){
            counter.put(s.charAt(right), counter.getOrDefault(s.charAt(right), 0) + 1);
            int maxCount = 0;
            for(Map.Entry<Character, Integer> pair: counter.entrySet()){
                maxCount = Math.max(maxCount, pair.getValue());
            }

            while(right - left + 1 - maxCount > k){
                counter.put(s.charAt(left), counter.get(s.charAt(left)) - 1);
                maxCount = 0;
                for(Map.Entry<Character, Integer> pair: counter.entrySet()){
                    maxCount = Math.max(maxCount, pair.getValue());
                }
                left ++;
            }
            longest = Math.max(longest, right - left + 1);
        }
         return longest;
    }
}
