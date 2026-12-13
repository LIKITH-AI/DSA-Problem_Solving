import java.util.*;
class Solution {
    public int maxDepth(String s) {
        int depth=0;
        int maxi=0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch == '('){
                depth+=1;
                
            }
            else if(ch==')'){
                depth-=1;
            }
            maxi=Math.max(maxi,depth);
        }
        return maxi;
    }
}