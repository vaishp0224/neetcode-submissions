class Solution {
    public boolean isAnagram(String s, String t) {
       char[] arr=s.toCharArray();
       char[] arr1=t.toCharArray();
       Arrays.sort(arr);
       Arrays.sort(arr1);
       int i=0;
       if(arr.length!=arr1.length){
        return false;
       }
       while(i<arr.length&& i<arr1.length){
        if(arr[i]==arr1[i]){
            i++;
        }
        else
        return false;
       }
    return true;  
    }
}
