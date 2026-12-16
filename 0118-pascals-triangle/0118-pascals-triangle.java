class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>>result=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            List<Integer>currentLevel=new ArrayList<>();
            for(int j=0;j<=i;j++){
                if(j==0||j==i){
                    currentLevel.add(1);
                }
                else{
                    int sum=result.get(i-1).get(j-1)+result.get(i-1).get(j);
                    currentLevel.add(sum);
                }
            }
            result.add(currentLevel);
        }
        return result;
    }
}