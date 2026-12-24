class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> counter = new HashMap<>();

        if(s.length() != t.length()){
            return false;
        }
        for(int i = 0; i < s.length(); i++){
            counter.put(s.charAt(i), counter.getOrDefault(s.charAt(i),0) + 1);
        }

        for(int j = 0; j < t.length(); j++){
            if(!counter.containsKey(t.charAt(j)) || counter.get(t.charAt(j)) == 0){
                return false;
            }
            counter.put(t.charAt(j), counter.get(t.charAt(j)) - 1);
        }
        return true;
    }
}
