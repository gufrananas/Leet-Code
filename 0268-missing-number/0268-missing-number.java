// class Solution {
//     public int missingNumber(int[] nums) {
//         int n=nums.length;
//         int expectedSum=(n*(n+1))/2;
//         int actualSum=0;
//         for(int i=0;i<n;i++){
//             actualSum=actualSum+nums[i];
//         }
//         return expectedSum-actualSum;
//     }
// }

class Solution {
    public int missingNumber(int[] nums){
        int xor=0;
        for(int i=0;i<=nums.length;i++){
            xor=xor^i;
        }
        for(int i=0;i<nums.length;i++){
            xor=xor^nums[i];
        }
        return xor;
    }
}