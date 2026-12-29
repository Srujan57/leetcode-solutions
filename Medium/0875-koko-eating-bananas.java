class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxPile = 0;
        for(int i = 0; i < piles.length; i++){
            if(piles[i] > maxPile){
                maxPile = piles[i];
            }
        }
        int low = 1;
        int high = maxPile;
        int mid = 0;

        while(low < high){
            long totalHours = 0;
            mid = low + ((high - low)/2);
            for(int i = 0; i < piles.length; i++){
                totalHours += piles[i]/mid;
                if(piles[i] % mid > 0){
                    totalHours += 1;
                }
            }

            if(totalHours <= h){
                high = mid;
            }else{
                low = mid + 1;
            }
            
        }
        return low;
    }
}
