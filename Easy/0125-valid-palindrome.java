class Solution {
    public boolean isPalindrome(String s) {
        int start = 0;
        int end = s.length() - 1;

        while(start < end){
            char startChar = s.charAt(start);
            char endChar = s.charAt(end);
            while(start < end && start < s.length() - 1 && (startChar < 65 && startChar > 57 || startChar < 48 || startChar > 90 && startChar < 97 || startChar > 122)){
                start ++;
                startChar = s.charAt(start);
            }

            while(start < end && (endChar < 65 && endChar > 57 || endChar < 48 || endChar > 90 && endChar < 97 || endChar > 122) && end > 0){
                end --;
                endChar = s.charAt (end);
            }


            if(startChar >= 65 && startChar <= 90){
                startChar += 32;
            }

            if(endChar >= 65 && endChar <= 90){
                endChar += 32;
            }


            if(startChar != endChar){
                return false;
            }

            start ++;
            end --;

        }

        return true;


    }
}
