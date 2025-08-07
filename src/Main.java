import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        //System.out.println(countSubstring("aabab", 3));
        System.out.println(countSubstringOptmized("abcc", 2));
    }

    public static int countSubstringOptmized(String s, int k){
        if (s.length() < k){
            return 0;
        }

        Map<Character, Integer> freq = new HashMap<>();
        int count = 0;

        for(int i=0; i<k; i++){
            char c = s.charAt(i);
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        if (freq.size() == k){
            count++;
        }

        for (int i = k; i<s.length(); i++){
            char toRemove = s.charAt(i-k);
            freq.put(toRemove, freq.get(toRemove) - 1);

            if (freq.get(toRemove) == 0){
                freq.remove(toRemove);
            }

            char toAdd = s.charAt(i);
            freq.put(toAdd, freq.getOrDefault(toAdd, 0) + 1);

            if (freq.size() == k){
                count++;
            }
        }

        return count;
    }

    public static int countSubstring(String s, int k){
        int count = 0;

        for (int i=0; i<=s.length() - k; i++){
            String sub = s.substring(i, i + k);
            Set<Character> set = new HashSet<>();
            for (char c : sub.toCharArray()){
                set.add(c);
                if (set.size() == k){
                    count++;
                }
            }
        }
        return count;
    }
}