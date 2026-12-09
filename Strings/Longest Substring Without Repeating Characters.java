import java.util.*;
class Solution{
    public int lengthOfLongestSubstring(String s){       //abcabcbb
        Set<Character> set = new HashSet<>();
        int l=0, r=0, MaxLen=0;
        while(r< s.length()){
            if(!set.contains(s.charAt(r))){
                set.add(s.charAt(r));    //a b c
                r++;   //3
                MaxLen= Math.max(MaxLen, r-l);
            }
            else{
                set.remove(s.charAt(l));
                l++;
            }
        }
        return MaxLen;
    }
}


