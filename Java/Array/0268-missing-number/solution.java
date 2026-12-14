class Solution {
    public int missingNumber(int[] arr) {
        int n=arr.length;
        long sum=(long)n*(n+1)/2;
        long arrSum=0;
        for(int ele:arr){
            arrSum+=ele;
        }
        return (int)(sum-arrSum);
    }
}