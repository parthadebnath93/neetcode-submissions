class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        int low = 0;
        int right = s.length() - 1;
        while (low < right) {
            char lowChar = s.charAt(low);
            char rightChar = s.charAt(right);
            if ((!(lowChar >= 48 && lowChar <= 57) && lowChar < 97 || lowChar > 122)) {
                low++;
                continue;
            }
            if (!(rightChar >= 48 && rightChar <= 57) && (rightChar < 97 || rightChar > 122)) {
                right--;
                continue;
            }
            if (lowChar == rightChar) {
                low++;
                right--;
            } else {
                return false;
            }
        }
        return true;
    }
}
