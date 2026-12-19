class Solution {
    public boolean isPrefixString(String s, String[] words) {

        int index = 0;

        for (String word : words) {

            for (int i = 0; i < word.length(); i++) {

                if (index >= s.length() || s.charAt(index) != word.charAt(i)) {
                    return false;
                }

                index++;
            }

            // Entire string matched
            if (index == s.length()) {
                return true;
            }
        }

        return false;
    }
}
