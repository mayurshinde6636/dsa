
        class Solution {
    public boolean wordPattern(String pattern, String s) {

        String[] arr = s.split(" ");

        if (pattern.length() != arr.length) {
            return false;
        }

        HashMap<Character, String> hm = new HashMap<>();
        HashMap<String, Character> hm2 = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {

            char ch = pattern.charAt(i);

            if (hm.containsKey(ch)) {
                if (!hm.get(ch).equals(arr[i])) {
                    return false;
                }
            } else {
                hm.put(ch, arr[i]);
            }

            if (hm2.containsKey(arr[i])) {
                if (hm2.get(arr[i]) != ch) {
                    return false;
                }
            } else {
                hm2.put(arr[i], ch);
            }
        }

        return true;
    }
  
}