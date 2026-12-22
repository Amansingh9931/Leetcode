class Solution {
    public List<Integer> spiralOrder(int[][] mat) {
        List<Integer> ans=new ArrayList<>();
        int r=mat.length,c=mat[0].length;
        int top=0,bottom=r-1,left=0,right=c-1;

        while(top<=bottom && left<=right){
            //left-->right
            for(int i=left;i<=right;i++){
                ans.add(mat[top][i]);
            }
            top++;

            //rightTop -->bottom
            for(int i=top;i<=bottom;i++){
                ans.add(mat[i][right]);
            }
            right--;

            //bottomRight --->left
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                ans.add(mat[bottom][i]);
                }
                bottom--;
            }
            //bottomLeft -->topLeft
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                ans.add(mat[i][left]);
                }
                left++;
            }   
        }

        return ans;
    }
}