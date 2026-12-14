class Solution {
    public int[][] transpose(int[][] a) {
        int n=a.length,m=a[0].length;
        int [][]b=new int[m][n];
        for(int i=0;i<b.length;i++){
            for(int j=0;j<b[0].length;j++){
                b[i][j]=a[j][i];
            }
        }
      return b;  
    }
}