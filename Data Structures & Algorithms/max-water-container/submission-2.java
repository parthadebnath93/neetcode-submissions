class Solution {
    public int maxArea(int[] heights) {
        int n=heights.length;
        int[] left=new int[n];
        left[0]=heights[0];
        int maxResult=0;
        for(int i=1;i<n;i++){
            left[i]=Integer.max(left[i-1],heights[i]);
        }
        int[] right=new int[n];
        right[n-1]=heights[n-1];
        for(int i=n-2;i>=0;i--){
            right[i]=Integer.max(heights[i],right[i+1]);
        }
        // System.out.println(Arrays.toString(left));
        // System.out.println(Arrays.toString(right));
        int low=0;
        int high=n-1;
        while(low<high){
            maxResult=Integer.max(maxResult,Integer.min(left[low],right[high])*(high-low));
            if(left[low]<right[high]){
                low++;
            }else{
                high--;
            }
        }
        return maxResult;
    }
}
