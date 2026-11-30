class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int low=0;
        int high=numbers.length-1;
        while(low<high){
            int lowNum=numbers[low];
            int highNum=numbers[high];
            if(lowNum+highNum>target){
                high--;
            }else if(lowNum+highNum<target){
                low++;
            }else{
                break;
            }
        }
        int[] result=new int[]{low+1,high+1};
        return result;
    }
}
