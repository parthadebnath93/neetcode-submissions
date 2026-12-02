class Solution {
    public int characterReplacement(String s, int k) {
        int result=0;
        int maxFreq=0;
        Map<Character, Integer> map=new HashMap<>();
        int left=0;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            map.merge(ch,1,Integer::sum);
            maxFreq=Integer.max(maxFreq,map.get(ch));
            if(((right-left+1)-maxFreq)>k){
                map.merge(s.charAt(left),-1,Integer::sum);
                left++;
            }
            result=Integer.max(result,right-left+1);
        }
        return result==0?0:result;
    }
}
