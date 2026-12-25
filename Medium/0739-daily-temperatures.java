class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();
        for(int i = 0; i < temperatures.length; i++){
            stack.push(i);
            int index = i+1;
            while(!stack.isEmpty() && index < temperatures.length && temperatures[index] >  temperatures[stack.peek()]){
                int prevDay = stack.pop();
                result[prevDay] = index - prevDay;
            }
            
        }

        return result;
    }
}
