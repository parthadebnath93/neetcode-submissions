class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        int low=0;
        int high=s.length()-1;
        while(low<high){
            char lowChar=s.charAt(low);
            char highChar=s.charAt(high);
            if(!(lowChar>=97 && lowChar<=122) && !(lowChar>=48 && lowChar<=57)){
                low++;
                continue;
            } if(!(highChar>=95 && highChar<=122) && !(highChar>=48 && highChar<=57)){
                high--;
                continue;
            } if(lowChar != highChar){
                return false;
            } if(lowChar==highChar){
                low++;
                high--;
            }
        }
        return true;
    }
}
