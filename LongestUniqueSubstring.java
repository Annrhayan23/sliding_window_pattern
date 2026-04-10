//TO FIND THE LONGEST SUBSTRING WITHOUT REPEATING CHARACTERS:
import java.util.*;
public class LongestUniqueSubstring{
    public static int lengthOfLongestSubstring(String s){
        Set<Character>set=new HashSet<>();
        int start=0;
        int maxLength=0;
        if(s==null||s.length()==0){
            return 0;
        }
        for(int end=0;end<s.length();end++){
            while(set.contains(s.charAt(end))){
                set.remove(s.charAt(start));
                start++;
            }
            set.add(s.charAt(end));
            maxLength=Math.max(maxLength,end-start+1);
        }
        return maxLength;
    }
    public static void main(String[]args){
        String s="abcabcabb";
        System.out.println( lengthOfLongestSubstring(s));
    }
}