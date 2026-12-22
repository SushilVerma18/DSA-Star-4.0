
class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count frequency
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Collect non-zero frequencies
        List<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        // Sort ascending
        Collections.sort(list);

        int deletions = 0;
        int distinct = list.size();

        // Remove smallest frequencies
        for (int i = 0; distinct > k; i++) {
            deletions += list.get(i);
            distinct--;
        }

        return deletions;
    }
}
