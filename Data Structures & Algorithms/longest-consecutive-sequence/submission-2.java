class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set=new TreeSet<>();
        for(int i:nums){
            set.add(i);
        }
        int lastNum=Integer.MIN_VALUE;
        int count=0;
        int maxCount=count;
        System.out.println(set);
        for(int i:set){
            if(lastNum==Integer.MIN_VALUE){
                count++;
                lastNum=i;
                continue;
            }
            else if(lastNum+1==i){
                count++;
            }else{
                maxCount=Integer.max(maxCount,count);
                count=1;
            }
            lastNum=i;
        }
        maxCount=Integer.max(maxCount,count);
        return maxCount;
    }
}
