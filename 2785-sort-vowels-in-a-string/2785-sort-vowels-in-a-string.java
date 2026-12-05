import java.util.*;

class Solution {
    public String sortVowels(String s) {

        StringBuilder vowels = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if ("aeiouAEIOU".indexOf(ch) != -1) {
                vowels.append(ch);
            }
        }

        char[] arr = vowels.toString().toCharArray();
        Arrays.sort(arr);

        StringBuilder result = new StringBuilder();
        int j = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if ("aeiouAEIOU".indexOf(ch) != -1) {
                result.append(arr[j]);
                j++;
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}