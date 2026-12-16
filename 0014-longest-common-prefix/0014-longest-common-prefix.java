class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix=strs[0];
        for(int i=0;i<strs.length;i++){
            while(!strs[i].startsWith(prefix)){
                prefix=prefix.substring(0,prefix.length()-1);
                if(prefix.isEmpty()){
                    return "";
                }
            }
        }
        return prefix;
    }
}
// class Solution {
//      public String longestCommonPrefix(String[] strs) {
//         String ans="";
//         for(int i=0;i<strs[0].length();i++){
//             char ch=strs[0].charAt(i);
//             for(int j=0;j<strs.length;j++){
//                 if(i>=strs[j].length() || ch!=strs[j].charAt(i)){
//                     return ans;
//                 }
//             }   
//             ans=ans+ch;   
//         }
//         return ans;
//      }
// }