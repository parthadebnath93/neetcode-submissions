class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> result=new HashSet<List<Integer>>();
        if(nums.length==3){
            if(IntStream.of(nums).sum()==0){
                result.add(Arrays.asList(nums[0],nums[1],nums[2]));
                
            }
            return result.stream().toList();
        }
        Arrays.sort(nums);
        int low=0;
        int high=nums.length-1;
        
        int n=nums.length;
        for(int i=0;i<n-2;i++){
            int temp=0-nums[i];
            int start=i+1;
            int end=n-1;
            while(start<end){
                if(nums[start]+nums[end]==temp){
                    result.add(Arrays.asList(nums[i],nums[start],nums[end]));
                    start++;
                    end--;
                }else if(nums[start]+nums[end]<temp){
                    start++;
                }else{
                    end--;
                }
            }
        }
        return result.stream().toList();
    }
}
