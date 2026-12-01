class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLength=0;
        int n=s.length();
        int low=0;
        int high=0;
        Map<Character, Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            while(map.containsKey(ch)){
                char temp=s.charAt(low++);
                map.remove(temp);
                if(ch==temp){
                    break;
                }
            }
            map.put(ch,1);
            maxLength=Integer.max(maxLength,i-low+1);
        }
        return maxLength;
    }
}
