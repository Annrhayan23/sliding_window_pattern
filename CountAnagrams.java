import java.util.*;
public class CountAnagrams {
    public static int countAnagrams(String s, String p) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : p.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        int start = 0, end = 0, count = map.size(), result = 0;
        while (end < s.length()) {
            char rightChar = s.charAt(end);
            if (map.containsKey(rightChar)) {
                map.put(rightChar, map.get(rightChar) - 1);
                if (map.get(rightChar) == 0) count--;
            }
            if (end - start + 1 == p.length()) {
                if (count == 0) result++;

                char leftChar = s.charAt(start);
                if (map.containsKey(leftChar)) {
                    map.put(leftChar, map.get(leftChar) + 1);
                    if (map.get(leftChar) == 1) count++;
                }
                start++;
            }
            end++;
        }
        return result;
    }
    public static void main(String[] args) {
        String s = "forxxorfxdofr";
        String p = "for";
        System.out.println(countAnagrams(s, p)); 
    }
} 