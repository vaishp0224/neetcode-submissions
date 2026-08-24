class Solution {
    public int[] twoSum(int[] nums, int target) {
     int[] arr=new int[2];
     for(int i=0;i<nums.length-1;i++){
        int p=nums[i];
        arr[0]=i;
        for(int j=i+1;j<nums.length;j++){
            if(p+nums[j]==target){
                arr[1]=j;
                break;
            }
        }
        if(arr[1]!=0)
        break;
     }
     return arr;   
    }
}
