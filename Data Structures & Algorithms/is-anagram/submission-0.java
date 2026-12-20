
class Solution {
    public boolean isAnagram(String s, String t) {
        // Char[] arr = s.toCharArray();
        //Array.sort(arr)
        // String sorted = new Strings(arr)

        // same for t

        // s and t == aqual, return true else false
        if (s.length() != t.length()){
            return false;
        }

        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();

        java.util.Arrays.sort(sChars);
        java.util.Arrays.sort(tChars);

        return java.util.Arrays.equals(sChars, tChars);

    }
}
