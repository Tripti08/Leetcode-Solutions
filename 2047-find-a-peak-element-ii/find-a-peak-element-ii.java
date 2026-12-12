class Solution {
    public int[] findPeakGrid(int[][] mat) {
      int m = mat.length;
      int n = mat[0].length;

      int left = 0, right = n-1;

      while(left <= right){
        int mid = left + (right-left)/2;

        int maxRow = 0;
        for(int i=0; i<m; i++){
            if(mat[i][mid] > mat[maxRow][mid]){
                maxRow = i;
            }
        }

        int leftVal = -1;
        if(mid-1 >= 0){
            leftVal = mat[maxRow][mid-1];
        }

        int rightVal = -1;
        if(mid+1 < n){
            rightVal = mat[maxRow][mid+1];
        }

        if(mat[maxRow][mid] > leftVal && mat[maxRow][mid] > rightVal){
            return new int[]{maxRow,mid};
        }

        if(rightVal > mat[maxRow][mid]){
            left = mid+1;
        }
        else{
            right = mid-1;
        }
      }   
      return new int[]{-1,-1};
    }
}